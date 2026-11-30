package com.thonha.backend.dto.response;

import com.thonha.backend.enums.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record TopUpResponse(
        Long topUpId,
        BigDecimal amount,
        BigDecimal paidAmount,
        TransactionStatus status,
        String statusDescription,
        String paymentCode,
        String qrUrl,
        String bankName,
        String bankAccount,
        String accountHolder,
        BigDecimal balance,
        LocalDateTime createdAt,
        LocalDateTime paidAt
) {
}
