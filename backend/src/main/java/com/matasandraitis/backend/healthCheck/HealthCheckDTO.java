package com.matasandraitis.backend.healthCheck;

import com.matasandraitis.backend.common.serviceType;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class HealthCheckDTO {
    private serviceType serviceType;
    private Boolean healthy;
    private Instant timestamp;
    private String HMAC;

    public String returnStringValue(){
        return this.serviceType + " " + this.healthy + " " + this.timestamp.toString() + " "+ this.HMAC;
    }
}
