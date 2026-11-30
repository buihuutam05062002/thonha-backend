package com.thonha.backend.dto.request;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SepayRequest {
    Long id;
    String gateway;
    String transactionDate;
    String accountNumber;
    String subAccount;
    String code;
    String content;
    String transferType;
    String description;
    Long transferAmount;
    String referenceCode;
    Long accumulated;
}
