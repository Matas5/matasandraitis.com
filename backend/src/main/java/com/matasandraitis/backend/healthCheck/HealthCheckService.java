package com.matasandraitis.backend.healthCheck;

import com.matasandraitis.backend.common.exception.DatabaseDeletionException;
import com.matasandraitis.backend.common.exception.InvalidHMACException;
import com.matasandraitis.backend.common.exception.InvalidHealthPointDTOException;
import org.springframework.stereotype.Service;

import javax.management.RuntimeOperationsException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.matasandraitis.backend.common.HMAC.generateHMAC;
import static com.matasandraitis.backend.common.HMAC.generateStringFromBodyHealthCheckDTO;

@Service
public class HealthCheckService {

    HealthCheckRepository healthCheckRepository;

    public HealthCheckService(HealthCheckRepository healthCheckRepository) {
        this.healthCheckRepository = healthCheckRepository;
    }

    public boolean databaseHealthCheck(){
        return healthCheckRepository.databaseHealthCheck();
    }

    public HealthCheckDTO createHealthPoint(HealthCheckDTO healthPointDTO) {
        System.out.println(healthPointDTO.returnStringValue());

        if (fieldsAreNull(healthPointDTO)) {
            throw new InvalidHealthPointDTOException();
        }
        else {
            HealthCheckEntity healthPoint = new HealthCheckEntity();
            healthPoint.setServiceType(healthPointDTO.getServiceType());
            healthPoint.setHealthy(healthPointDTO.getHealthy());
            healthPoint.setTimestamp(healthPointDTO.getTimestamp());

            healthPoint.setHMAC(generateHMAC(generateStringFromBodyHealthCheckDTO(healthPointDTO)));

            if(HMACsDoNotMatch(healthPointDTO, healthPoint)) {
                throw new InvalidHMACException(healthPoint.getHMAC());
            }

            healthCheckRepository.create(healthPoint);

            return convertToDTO(healthPoint);
        }
    }

    public HealthCheckDTO createHealthPoint(HealthCheckDTO healthPointDTO, Instant timestamp) {
        if (fieldsAreNull(healthPointDTO)) {
            throw new InvalidHealthPointDTOException();
        }
        else {
            HealthCheckEntity healthPoint = new HealthCheckEntity();
            healthPoint.setServiceType(healthPointDTO.getServiceType());
            healthPoint.setHealthy(healthPointDTO.getHealthy());
            healthPoint.setTimestamp(timestamp);

            healthPoint.setHMAC(generateHMAC(generateStringFromBodyHealthCheckDTO(healthPointDTO)));

            if(HMACsDoNotMatch(healthPointDTO, healthPoint)) {
                throw new InvalidHMACException(healthPoint.getHMAC());
            }

            healthCheckRepository.create(healthPoint);

            return convertToDTO(healthPoint);
        }
    }

    public List<HealthCheckDTO> addHealthPointList(List<HealthCheckDTO> healthPointDTOlist) {
        List<HealthCheckDTO> createdHealthPointList = new ArrayList<>();

        for(HealthCheckDTO healthPointDTO : healthPointDTOlist) {
            createdHealthPointList.add(createHealthPoint(healthPointDTO, healthPointDTO.getTimestamp()));
        }
        return createdHealthPointList;
    }

    public List<HealthCheckDTO> getHealthPointList(long daysOfData) {
        List<HealthCheckDTO> resultHealthPointList = new ArrayList<>();
        List<HealthCheckEntity> healthPointEntityList = new ArrayList<>();

        Instant oldestNeededRecord = Instant.now().minus(Duration.ofDays(daysOfData));

        healthPointEntityList = healthCheckRepository.findAllRecentData(oldestNeededRecord);

        for(HealthCheckEntity healthpointEntity : healthPointEntityList ) {
            resultHealthPointList.add(convertToDTO(healthpointEntity));
        }

        return resultHealthPointList;
    }

    public void deleteAllHealthChecks() {
        boolean result = healthCheckRepository.deleteAllHealthChecks();
        if(!result) {
            throw new DatabaseDeletionException();
        }
    }

    private HealthCheckDTO convertToDTO(HealthCheckEntity healthCheckEntity) {
        HealthCheckDTO healthCheckDTO = new HealthCheckDTO();
        healthCheckDTO.setServiceType(healthCheckEntity.getServiceType());
        healthCheckDTO.setHealthy(healthCheckEntity.getHealthy());
        healthCheckDTO.setTimestamp(healthCheckEntity.getTimestamp());
        healthCheckDTO.setHMAC(healthCheckEntity.getHMAC());
        return healthCheckDTO;
    }

    private boolean fieldsAreNull(HealthCheckDTO healthPointDTO) {
        if(healthPointDTO.getHealthy() == null
        || healthPointDTO.getServiceType() == null
        || healthPointDTO.getHMAC() == null) return true;
        else return false;
    }

    private boolean HMACsDoNotMatch(HealthCheckDTO healthPointDTO, HealthCheckEntity healthPointEntity) {
        //naudojam equals, o ne ==, nes jei inicijuojam entity ir nors ir sutampa gali rodyti kaip false
        if (healthPointDTO.getHMAC().equals(healthPointEntity.getHMAC())) {
            return false;
        }
        else return true;
    }

}
