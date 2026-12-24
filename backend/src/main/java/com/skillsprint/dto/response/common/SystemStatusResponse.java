package com.skillsprint.dto.response.common;

import java.time.Instant;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SystemStatusResponse {

    boolean enabled;
    boolean maintenance;
    boolean scheduled;
    String message;
    Instant startAt;
    Instant endAt;
}
