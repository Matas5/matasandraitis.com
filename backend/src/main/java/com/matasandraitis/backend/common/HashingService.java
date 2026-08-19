package com.matasandraitis.backend.common;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

public class HashingService {

    public static byte[] generateSalt(int length) {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[length]; //array of 16 bytes
        random.nextBytes(salt);  // replaces all bytes with random values
        return salt;
    }

    //galima naudoti storing passwordus, storini tik hash ir tikrini tik hash
    public static String hash256(String input, byte[] salt) {
        try {
            // MessageDigest provides hashing algorithms
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256"); // SHA-256bits = 32bytes

            sha256.update(salt); //adds random salt to the instance of the algorithm

            // input.getBytes -> changes our input from string to bytes ("ABC" -> [65, 66, 67])
            // sha256.digest -> runs the sha256 algorithm over our bytes and stores the output in hashBytes (32bytes)

            byte[] inputBytes = input.getBytes(StandardCharsets.UTF_8);

            byte[] hashBytes = sha256.digest(inputBytes);

            // takes bytes and converts to hex which gets stored in a string (to make it more readable, not 0 and 1
            String generatedHash = HexFormat.of().formatHex(hashBytes);

            return generatedHash;

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }
}
