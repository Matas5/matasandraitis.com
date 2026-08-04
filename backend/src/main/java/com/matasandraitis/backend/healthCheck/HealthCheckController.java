
package com.matasandraitis.backend.healthCheck;

import com.matasandraitis.backend.common.serviceType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
    public ResponseEntity<HealthCheckDTO> getBackendHealthCheck(@RequestBody HealthCheckDTO healthPointDto) {
        HealthCheckDTO createdHealthPoint = new HealthCheckDTO();
        createdHealthPoint = healthCheckService.createHealthCheck(healthPointDto);
        return new ResponseEntity<HealthCheckDTO>(createdHealthPoint, HttpStatus.CREATED);
    }

    @PostMapping("/healthPointList")
    public ResponseEntity<List<HealthCheckDTO>> getBackendHealthCheckList(@RequestBody List<HealthCheckDTO> healthPointDtoList) {
        List<HealthCheckDTO> createdHealthPointList = new ArrayList<>();
        createdHealthPointList = healthCheckService.addHealthCheckList(healthPointDtoList);
        return new ResponseEntity<List<HealthCheckDTO>>(createdHealthPointList, HttpStatus.CREATED);
    }
}
