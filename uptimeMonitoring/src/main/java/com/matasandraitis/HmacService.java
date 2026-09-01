package com.matasandraitis;

import com.matasandraitis.dataTypes.HealthCheckDTO;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.Properties;

public class HmacService {

    public static String generateHMAC(String data) {
        try {
            String key = getSecretKey();
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256"); //Returns a Mac object that implements the specified MAC algorithm.
            mac.init(secretKey); //Initializes this Mac object with the given key.
            String hmac = HexFormat.of().formatHex(mac.doFinal(data.getBytes(StandardCharsets.UTF_8))); //Finishes the MAC operation.
            //System.out.println(hmac);
            return hmac;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getSecretKey() {
        /*
        //try with resources (java will close the input stream when the block finishes)
        try (InputStream inputStream = HmacService.class //the path stuff I'm not sure how that works
                .getClassLoader()
                .getResourceAsStream("application-local.properties")) {

            if (inputStream == null) {
                throw new IllegalStateException("application-local.properties not found");
            }

            Properties properties = new Properties();
            properties.load(inputStream);

            String secretKey = properties.getProperty("secretKey");

            if (secretKey == null || secretKey.isBlank()) {
                throw new IllegalStateException("secretKey is missing");
            }

            return secretKey;

        } catch (IOException e) {
            throw new IllegalStateException("Could not read application-local.properties", e);
        }

        */
        String key = System.getenv("HMAC_SECRET");
        if (key == null) {
            return "";
        } else  {
            return key;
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
