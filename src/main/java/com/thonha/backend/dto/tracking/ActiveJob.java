package com.thonha.backend.dto.tracking;

public record ActiveJob(Long id, String requestCode, String status, String category,
                        String description, String addressText, Double lat, Double lng) {
}
