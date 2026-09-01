package com.matasandraitis;

import com.matasandraitis.dataTypes.HealthCheckDTO;
import com.matasandraitis.dataTypes.serviceType;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static com.matasandraitis.ApiClient.*;
import static com.matasandraitis.HmacService.generateHMAC;
import static com.matasandraitis.HmacService.generateStringFromBodyHealthCheckDTO;

import com.matasandraitis.HmacService.*;

public class HealthChecker {

    public static List<HealthCheckDTO> doHealthCheck() {
        List<HealthCheckDTO> healthCheckList= new ArrayList<>();

        HealthCheckDTO backendHealthCheck = new HealthCheckDTO();
        HealthCheckDTO databaseHealthCheck = new HealthCheckDTO();
        HealthCheckDTO frontendHealthCheck = new HealthCheckDTO();

        backendIsHealthy(backendHealthCheck);
        frontendIsHealthy(frontendHealthCheck);
        databaseIsHealthy(databaseHealthCheck);

        healthCheckList.add(backendHealthCheck);
        healthCheckList.add(frontendHealthCheck);
        healthCheckList.add(databaseHealthCheck);

        return healthCheckList;
    }

    public static String postHealthCheck(List<HealthCheckDTO> healthCheckList){
        String response = postHealthCheckList(healthCheckList);
        System.out.println(response);
        return response;
    }

    private static void frontendIsHealthy(HealthCheckDTO frontendHealthCheck) {
        frontendHealthCheck.setServiceType(serviceType.FRONTEND);
        frontendHealthCheck.setHealthy(sendFrontendHealthCheck());
        frontendHealthCheck.setTimestamp(Instant.now());
        frontendHealthCheck.setHmac(generateHMAC(generateStringFromBodyHealthCheckDTO(frontendHealthCheck)));
    }

    private static void backendIsHealthy(HealthCheckDTO backendHealthCheck) {
        backendHealthCheck.setServiceType(serviceType.BACKEND);
        backendHealthCheck.setHealthy(sendBackendHealthCheck());
        backendHealthCheck.setTimestamp(Instant.now());
        backendHealthCheck.setHmac(generateHMAC(generateStringFromBodyHealthCheckDTO(backendHealthCheck)));
    }

    private static void databaseIsHealthy(HealthCheckDTO databaseHealthCheck) {
        databaseHealthCheck.setServiceType(serviceType.DATABASE);
        databaseHealthCheck.setHealthy(sendDatabaseHealthCheck());
        databaseHealthCheck.setTimestamp(Instant.now());
        databaseHealthCheck.setHmac(generateHMAC(generateStringFromBodyHealthCheckDTO(databaseHealthCheck)));
    }
}
