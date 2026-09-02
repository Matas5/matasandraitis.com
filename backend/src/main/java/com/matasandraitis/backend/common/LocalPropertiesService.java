package com.matasandraitis.backend.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class LocalPropertiesService {

    public static String getKey(String keyName) {
        //try with resources (java will close the input stream when the block finishes)
        try (InputStream inputStream = HMAC.class //the path stuff I'm not sure how that works
                .getClassLoader()
                .getResourceAsStream("application-local.properties")) {

            if (inputStream == null) {
                throw new IllegalStateException("application-local.properties not found");
            }

            Properties properties = new Properties();
            properties.load(inputStream);

            String secretKey = properties.getProperty(keyName);

            if (secretKey == null || secretKey.isBlank()) {
                throw new IllegalStateException(keyName + " is missing");
            }

            return secretKey;

        } catch (IOException e) {
            throw new IllegalStateException("Could not read application-local.properties", e);
        }
    }
}
