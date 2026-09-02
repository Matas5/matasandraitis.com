package com.matasandraitis.backend.common;

import org.junit.jupiter.api.Test;

import static com.matasandraitis.backend.common.HMAC.*;
import static com.matasandraitis.backend.common.LocalPropertiesService.getKey;
import static org.junit.jupiter.api.Assertions.*;

public class HMACTest {
    @Test
    void  shouldReturnHMAC() {
        String dataToSign = "dataToSign";
        String secretKey = "secretKey";
        String result = generateHMAC(dataToSign);
        assertNotNull(result);
    }

    @Test
    void shouldReturnDifferentHMAC() {
        String dataToSign = "dataToSign";
        String dataToSign2 = "dataToSign2";
        String secretKey = "secretKey";
        String result = generateHMAC(dataToSign);
        String result2 = generateHMAC(dataToSign2);
        assertNotEquals(result, result2);
    }

    @Test
    void shouldReturnSameHMAC() {
        String dataToSign = "dataToSign";
        String secretKey = "secretKey";
        String result = generateHMAC(dataToSign);
        String result2 = generateHMAC(dataToSign);
        assertEquals(result, result2);
    }

    @Test
    void shouldReturnSecretKey() {
        String key = getKey("secretKey");
        assertNotNull(key);
    }
}
