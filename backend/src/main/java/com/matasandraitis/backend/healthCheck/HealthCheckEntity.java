package com.matasandraitis.backend.healthCheck;

import com.matasandraitis.backend.common.serviceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter

@Entity
@Table(name="HealthCheckEntity")
public class HealthCheckEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    private serviceType serviceType;

    private LocalDateTime timestamp; // LocalDateTime.now();
    private boolean healthy;
}
