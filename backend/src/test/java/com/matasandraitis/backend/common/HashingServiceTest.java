package com.matasandraitis.backend.common;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static com.matasandraitis.backend.common.HashingService.hash256;
import static org.junit.jupiter.api.Assertions.*;

public class HashingServiceTest {

    @Test
    void shouldGenerateHash()  {
        String generatedHash = hash256("MatasAndraitis232");
        assertNotNull(generatedHash);
    }

    @Test
    void generatedHash256ShouldBe32Bytes() {
        String generatedHash = hash256("MatasAndraitis232");
        int length = generatedHash.length();
        assertEquals(64, length); //Kadangi pavertem mes i Hex, tai character skaicius padvigubejo
    }
}
