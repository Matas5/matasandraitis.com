package com.matasandraitis;

import com.matasandraitis.dataTypes.HealthCheckDTO;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

public class ApiClient {

    public static Boolean sendFrontendHealthCheck() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:80"))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> response = HttpClient.newBuilder()
                    .build()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.statusCode() == 200;
        } catch(Exception e) {
            return false;
        }
    }


    public static Boolean sendBackendHealthCheck(){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:8080/api/health"))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> response = HttpClient.newBuilder()
                    .build()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.statusCode() == 200;
        } catch(Exception e) {
           return false;
        }
    }

    public static Boolean sendDatabaseHealthCheck(){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:8080/api/health-db"))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> response = HttpClient.newBuilder()
                    .build()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return response.statusCode() == 200;
        } catch(Exception e) {
            return false;
        }
    }

    public static HealthCheckDTO postHealthCheck(HealthCheckDTO healthCheckDTO) {
        try{
            ObjectMapper mapper = new ObjectMapper(); //Nezino kaip serializuoti instant, todel luzta
            mapper.registerModule(new JavaTimeModule());
            String json = mapper.writeValueAsString(healthCheckDTO);
            //System.out.println(json);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:8080/api/healthPoint"))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = HttpClient.newBuilder()
                    .build()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return mapper.readValue(response.body(), HealthCheckDTO.class);
            //return String.valueOf(response.statusCode());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return new HealthCheckDTO();
        }
    }

    public static String postHealthCheckList(List<HealthCheckDTO> healthCheckDTOList) {
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            String json = mapper.writeValueAsString(healthCheckDTOList);
            System.out.println(json);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:8080/api/healthPointList"))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = HttpClient.newBuilder()
                    .build()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            //return mapper.readValue(response.body(), HealthCheckDTO.class);
            return String.valueOf(response.statusCode());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return new HealthCheckDTO().returnStringValue();
        }
    }
}