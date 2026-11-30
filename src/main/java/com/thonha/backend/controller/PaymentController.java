package com.thonha.backend.controller;

import com.thonha.backend.common.ApiResponse;
import com.thonha.backend.dto.response.PaymentResponse;
import com.thonha.backend.security.CurrentUserProvider;
import com.thonha.backend.service.PaymentTransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/repair-requests/{requestId}/payment")
public class PaymentController {

    private final PaymentTransactionService paymentService;
    private final CurrentUserProvider currentUserProvider;

    public PaymentController(PaymentTransactionService paymentService, CurrentUserProvider currentUserProvider) {
        this.paymentService = paymentService;
        this.currentUserProvider = currentUserProvider;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> get(@PathVariable Long requestId) {
        return ResponseEntity.ok(ApiResponse.success(
                paymentService.getForRequest(currentUserProvider.requireUserId(), requestId)));
    }
}
