package com.matasandraitis.backend.healthCheck;

import com.matasandraitis.backend.common.serviceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

@Getter
@Setter

@Entity
@Table(name="HealthCheckEntity")
public class HealthCheckEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    private serviceType serviceType;

    private Instant timestamp; // Instant.now()
    //private ZonedDateTime zdt;

    private boolean healthy;

    private String HMAC;
}
