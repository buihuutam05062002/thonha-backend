package com.thonha.backend.service;

import com.thonha.backend.common.ApiException;
import com.thonha.backend.common.ErrorCode;
import com.thonha.backend.dto.tracking.ActiveJob;
import com.thonha.backend.dto.tracking.LocationMessage;
import com.thonha.backend.dto.tracking.TrackingEvent;
import com.thonha.backend.dto.tracking.TrackingSnapshot;
import com.thonha.backend.entity.RepairRequest;
import com.thonha.backend.entity.User;
import com.thonha.backend.enums.RepairStatus;
import com.thonha.backend.repository.RepairRequestRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class TrackingService {

    private static final List<RepairStatus> TRACKABLE = List.of(RepairStatus.MATCHED, RepairStatus.ON_THE_WAY);
    private static final double AVG_SPEED_KMH = 25.0;
    private static final long MIN_INTERVAL_MS = 1000;

    private final RepairRequestRepository requests;
    private final SimpMessagingTemplate broker;
    private final Map<Long, TrackingEvent> last = new ConcurrentHashMap<>();

    public TrackingService(RepairRequestRepository requests, SimpMessagingTemplate broker) {
        this.requests = requests;
        this.broker = broker;
    }

    @Transactional(readOnly = true)
    public void handleLocation(Long requestId, Long userId, LocationMessage m) {
        if (m == null || m.lat() == null || m.lng() == null
                || m.lat() < -90 || m.lat() > 90 || m.lng() < -180 || m.lng() > 180) {
            throw new ApiException(ErrorCode.INVALID_REQUEST, "Vị trí không hợp lệ");
        }
        RepairRequest r = requests.findById(requestId)
                .orElseThrow(() -> new ApiException(ErrorCode.REQUEST_NOT_FOUND));
        if (r.getWorker() == null || !r.getWorker().getUser().getId().equals(userId)) {
            throw new ApiException(ErrorCode.FORBIDDEN, "Bạn không phải thợ phụ trách yêu cầu này");
        }
        if (!TRACKABLE.contains(r.getStatus())) {
            throw new ApiException(ErrorCode.UNPROCESSABLE_ENTITY, "Yêu cầu không ở trạng thái có thể theo dõi vị trí");
        }

        long now = System.currentTimeMillis();
        TrackingEvent prev = last.get(requestId);
        if (prev != null && now - prev.updatedAt() < MIN_INTERVAL_MS) {
            return;
        }

        Long distance = null;
        Integer eta = null;
        if (r.getLat() != null && r.getLng() != null) {
            double meters = haversineMeters(m.lat(), m.lng(), r.getLat().doubleValue(), r.getLng().doubleValue());
            distance = Math.round(meters);
            eta = meters < 50 ? 0 : (int) Math.ceil(meters / 1000.0 / AVG_SPEED_KMH * 60.0);
        }

        TrackingEvent ev = new TrackingEvent(requestId, r.getStatus().name(), m.lat(), m.lng(), m.heading(),
                distance, eta, now);
        last.put(requestId, ev);
        broker.convertAndSend("/topic/requests/" + requestId + "/location", ev);
    }

    @Transactional(readOnly = true)
    public TrackingSnapshot snapshot(Long requestId, Long userId) {
        if (!canView(userId, false, requestId)) {
            throw new ApiException(ErrorCode.REQUEST_NOT_FOUND);
        }
        RepairRequest r = requests.findById(requestId)
                .orElseThrow(() -> new ApiException(ErrorCode.REQUEST_NOT_FOUND));

        TrackingSnapshot.WorkerInfo worker = null;
        if (r.getWorker() != null) {
            User u = r.getWorker().getUser();
            worker = new TrackingSnapshot.WorkerInfo(u.getFullName(), u.getPhoneNumber(), u.getAvatarUrl(),
                    r.getWorker().getAverageRating());
        }
        TrackingEvent loc = null;
        if (TRACKABLE.contains(r.getStatus())) {
            loc = last.get(requestId);
        } else {
            last.remove(requestId);
        }
        return new TrackingSnapshot(r.getId(), r.getRequestCode(), r.getStatus().name(),
                new TrackingSnapshot.Destination(toDouble(r.getLat()), toDouble(r.getLng()), r.getAddressText()),
                worker, loc);
    }

    @Transactional(readOnly = true)
    public List<ActiveJob> activeJobs(Long userId) {
        return requests.findActiveByWorkerUser(userId, TRACKABLE).stream()
                .map(r -> new ActiveJob(r.getId(), r.getRequestCode(), r.getStatus().name(),
                        r.getCategory() == null ? null : r.getCategory().getName(),
                        r.getDescription(), r.getAddressText(), toDouble(r.getLat()), toDouble(r.getLng())))
                .toList();
    }

    public boolean canView(Long userId, boolean admin, Long requestId) {
        if (admin) {
            return requests.existsById(requestId);
        }
        return requests.existsByIdAndCustomerId(requestId, userId)
                || requests.existsByIdAndWorker_User_Id(requestId, userId);
    }

    private static Double toDouble(BigDecimal v) {
        return v == null ? null : v.doubleValue();
    }

    private static double haversineMeters(double lat1, double lng1, double lat2, double lng2) {
        final double R = 6_371_000;
        double dLat = Math.toRadians(lat2 - lat1), dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return 2 * R * Math.asin(Math.min(1, Math.sqrt(a)));
    }
}
