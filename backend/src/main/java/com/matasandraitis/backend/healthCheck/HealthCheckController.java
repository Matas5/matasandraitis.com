
package com.matasandraitis.backend.healthCheck;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static com.matasandraitis.backend.common.LocalPropertiesService.getKey;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class HealthCheckController {

    private final HealthCheckService healthCheckService;

    public HealthCheckController(HealthCheckService healthCheckService) {
        this.healthCheckService = healthCheckService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> backendHealthCheck(){
        return new ResponseEntity<String>("Backend is functional", HttpStatus.OK);
    }

    @GetMapping("/health-db")
    public ResponseEntity<String> databaseHealthCheck(){
        System.out.println("Got to database health check 1");
        if (healthCheckService.databaseHealthCheck()) {
            return new ResponseEntity<String>("Database is functional", HttpStatus.OK);
        }
        return new ResponseEntity<String>("Backend is functional, but database is not", HttpStatus.SERVICE_UNAVAILABLE);
    }

    @PostMapping("/healthPoint")
    public ResponseEntity<HealthCheckDTO> postBackendHealthCheck(@RequestBody HealthCheckDTO healthPointDto) {
        HealthCheckDTO createdHealthPoint = healthCheckService.createHealthPoint(healthPointDto);
        return new ResponseEntity<HealthCheckDTO>(createdHealthPoint, HttpStatus.CREATED);
    }

    @PostMapping("/healthPointList")
    public ResponseEntity<List<HealthCheckDTO>> postBackendHealthCheckList(@RequestBody List<HealthCheckDTO> healthPointDtoList) {
        List<HealthCheckDTO> createdHealthPointList = new ArrayList<>();
        createdHealthPointList = healthCheckService.addHealthPointList(healthPointDtoList);
        return new ResponseEntity<List<HealthCheckDTO>>(createdHealthPointList, HttpStatus.CREATED);
    }

    @GetMapping("/healthPointList")
    public ResponseEntity<List<HealthCheckDTO>> getBackendHealthCheckList(@RequestBody long daysOfData) {
        List<HealthCheckDTO> requestedHealthPointList = new ArrayList<>();
        requestedHealthPointList = healthCheckService.getHealthPointList(daysOfData);
        return new ResponseEntity<List<HealthCheckDTO>>(requestedHealthPointList, HttpStatus.OK);
    }

    @DeleteMapping("/admin/healthData")
    public ResponseEntity<Void> deleteAllHealthChecks(@RequestHeader("adminKey" ) String adminKey) {
        if(adminKey.equals(getKey("adminKey"))) {
            healthCheckService.deleteAllHealthChecks();
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
