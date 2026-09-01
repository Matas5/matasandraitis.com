package com.matasandraitis.dataTypes;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Getter
@Setter

@JsonIgnoreProperties(ignoreUnknown = true)
public class HealthCheckDTO {
    @JsonSerialize(as= ServiceType.class)
    private ServiceType serviceType;

    private boolean healthy;
    private Instant timestamp;

    @JsonProperty("HMAC")
    private String hmac;

    public String returnStringValue(){
        return this.serviceType + " " + this.healthy + " " + this.timestamp + " "+ this.hmac;
    }

    public boolean getHealthy(){
        return this.healthy;
    }
}
