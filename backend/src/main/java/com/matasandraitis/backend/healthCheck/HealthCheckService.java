package com.matasandraitis.backend.healthCheck;

import com.matasandraitis.backend.common.SupportedTimeZones;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.matasandraitis.backend.common.HMAC.generateHMAC;
import static com.matasandraitis.backend.common.HMAC.generateStringFromBody;

@Service
public class HealthCheckService {

    HealthCheckRepository healthCheckRepository;

    public HealthCheckService(HealthCheckRepository healthCheckRepository) {
        this.healthCheckRepository = healthCheckRepository;
    }

    public boolean databaseHealthCheck(){
        System.out.println("Got to database health check 2");
        return healthCheckRepository.databaseHealthCheck();
    }

    public HealthCheckDTO createHealthCheck(HealthCheckDTO healthPointDTO) {
        HealthCheckEntity healthPoint = new HealthCheckEntity();
        healthPoint.setServiceType(healthPointDTO.getServiceType());
        healthPoint.setHealthy(healthPointDTO.isHealthy());
        healthPoint.setTimestamp(Instant.now());

        healthPoint.setHMAC(generateHMAC(generateStringFromBody(healthPoint)));

        healthCheckRepository.create(healthPoint);

        return convertToDTO(healthPoint);
    }

    public HealthCheckDTO createHealthCheck(HealthCheckDTO healthPointDTO, Instant timestamp) {
        HealthCheckEntity healthPoint = new HealthCheckEntity();
        healthPoint.setServiceType(healthPointDTO.getServiceType());
        healthPoint.setHealthy(healthPointDTO.isHealthy());
        healthPoint.setTimestamp(timestamp);

        healthPoint.setHMAC(generateHMAC(generateStringFromBody(healthPoint)));

        healthCheckRepository.create(healthPoint);

        return convertToDTO(healthPoint);
    }

    public List<HealthCheckDTO> addHealthCheckList(List<HealthCheckDTO> healthPointDTOlist) {
        List<HealthCheckDTO> createdHealthPointList = new ArrayList<>();

        for(HealthCheckDTO healthPointDTO : healthPointDTOlist) {
            createdHealthPointList.add(createHealthCheck(healthPointDTO, healthPointDTO.getTimestamp()));
        }
        return createdHealthPointList;
    }

    private HealthCheckDTO convertToDTO(HealthCheckEntity healthCheckEntity) {
        HealthCheckDTO healthCheckDTO = new HealthCheckDTO();
        healthCheckDTO.setServiceType(healthCheckEntity.getServiceType());
        healthCheckDTO.setHealthy(healthCheckEntity.isHealthy());
        healthCheckDTO.setTimestamp(healthCheckEntity.getTimestamp());
        healthCheckDTO.setHMAC(healthCheckEntity.getHMAC());
        return healthCheckDTO;
    }

    private HealthCheckEntity convertToEntity(HealthCheckDTO healthCheckDTO) {
        return new HealthCheckEntity();
    }
}
