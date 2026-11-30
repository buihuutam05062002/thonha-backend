package com.thonha.backend.dto.ai;

import lombok.*;
import lombok.experimental.FieldDefaults;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class IncidentSuggestionResponse {
    Long categoryId;
    String categoryName;
    Double confidence;
    String summary;
    String reason;
}
