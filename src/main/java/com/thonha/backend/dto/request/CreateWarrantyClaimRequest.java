package com.thonha.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateWarrantyClaimRequest {
    @NotNull(message = "Thiếu mã yêu cầu")
    Long requestId;

    @NotNull(message = "Vui lòng chọn hạng mục (báo giá) cần bảo hành")
    Long quotationId;
    
    @NotBlank(message = "Vui lòng mô tả sự cố")
    @Size(min = 10,max = 1000,message = "Mô tả cần 10 đến 1000 ký tự")
    String description;
}
