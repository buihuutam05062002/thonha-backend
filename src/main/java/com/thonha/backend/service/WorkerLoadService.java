package com.thonha.backend.service;

import com.thonha.backend.common.ApiException;
import com.thonha.backend.common.ErrorCode;
import com.thonha.backend.repository.WorkerProfileRepository;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
public class WorkerLoadService {

    public static final int MAX_ACTIVE_JOBS = 3;

    final WorkerProfileRepository workerProfileRepository;
    final WalletService walletService;

    public WorkerLoadService(WorkerProfileRepository workerProfileRepository, WalletService walletService) {
        this.workerProfileRepository = workerProfileRepository;
        this.walletService = walletService;
    }

    @Transactional
    public void assignJob(Long workerProfileId) {
        walletService.assertCanTakeJobs(workerProfileId);
        if (workerProfileRepository.tryIncrementOngoing(workerProfileId, MAX_ACTIVE_JOBS) == 0) {
            throw new ApiException(ErrorCode.WORKER_HAS_ONGOING_JOBS,
                    "Bạn đang làm tối đa " + MAX_ACTIVE_JOBS + " đơn cùng lúc, hãy hoàn thành bớt trước khi nhận thêm");
        }
        workerProfileRepository.markBusyIfFull(workerProfileId, MAX_ACTIVE_JOBS);
    }

    @Transactional
    public void releaseJob(Long workerProfileId) {
        if (workerProfileRepository.decrementOngoing(workerProfileId) > 0) {
            workerProfileRepository.markReadyIfFree(workerProfileId, MAX_ACTIVE_JOBS);
        }
    }
}
