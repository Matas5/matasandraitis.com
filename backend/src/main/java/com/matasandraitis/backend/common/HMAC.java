package com.matasandraitis.backend.common;

import com.matasandraitis.backend.healthCheck.HealthCheckDTO;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

import static com.matasandraitis.backend.common.LocalPropertiesService.getKey;

public class HMAC {

    public static String generateHMAC(String data) {
        try {
            String key = getKey("secretKey");
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256"); //Returns a Mac object that implements the specified MAC algorithm.
            mac.init(secretKey); //Initializes this Mac object with the given key.
            String hmac = HexFormat.of().formatHex(mac.doFinal(data.getBytes(StandardCharsets.UTF_8))); //Finishes the MAC operation.
            System.out.println(hmac);
            return hmac;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String generateStringFromBodyHealthCheckDTO(HealthCheckDTO healthCheckDTO) {
        String data;
        data = String.valueOf(healthCheckDTO.getServiceType()) +
                String.valueOf(healthCheckDTO.getHealthy()) +
                String.valueOf(healthCheckDTO.getTimestamp());
        return data;
    }
}
