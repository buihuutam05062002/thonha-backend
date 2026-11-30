package com.thonha.backend.dto.request;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class WorkerLocationMessage {
    Long requestId;
    Double workerLat;
    Double workerLng;
}
