package com.thonha.backend.dto.response;

import com.thonha.backend.enums.PaymentMethod;
import com.thonha.backend.enums.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long paymentId,
        Long requestId,
        BigDecimal amount,
        TransactionStatus status,
        String statusDescription,
        PaymentMethod method,
        String paymentCode,
        String qrUrl,
        String bankName,
        String bankAccount,
        String accountHolder,
        LocalDateTime createdAt
) {
}
