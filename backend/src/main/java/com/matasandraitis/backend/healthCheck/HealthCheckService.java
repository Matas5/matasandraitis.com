package com.matasandraitis.backend.healthCheck;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class HealthCheckService {

    HealthCheckRepository healthCheckRepository;

    public HealthCheckService(HealthCheckRepository healthCheckRepository) {
        this.healthCheckRepository = healthCheckRepository;
    }

    public void createHealthCheck(HealthCheckEntity healthPoint) {

    }

    public boolean databaseHealthCheck(){
        System.out.println("Got to database health check 2");
        return healthCheckRepository.databaseHealthCheck();
    }
}
