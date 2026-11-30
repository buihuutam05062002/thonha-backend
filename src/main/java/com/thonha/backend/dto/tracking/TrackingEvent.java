package com.thonha.backend.dto.tracking;

public record TrackingEvent(Long requestId, String status, double lat, double lng, Double heading,
                            Long distanceMeters, Integer etaMinutes, long updatedAt) {
}
