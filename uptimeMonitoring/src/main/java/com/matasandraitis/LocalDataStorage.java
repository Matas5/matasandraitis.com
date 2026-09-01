package com.matasandraitis;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.matasandraitis.dataTypes.HealthCheckDTO;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LocalDataStorage {
    private static LocalDataStorage instance;

    //private final String basePath;
    private final File outputFile;

    private LocalDataStorage() {
        outputFile = new File("data/healthCheckData.json");

        File parent = outputFile.getParentFile();

        if (!parent.exists() && !parent.mkdirs()) {
            System.exit(-1);
        }
    }

    public static LocalDataStorage getInstance() {
        if (instance == null) {
            instance = new LocalDataStorage();
        }
        return instance;
    }

    public void addToStorage(List<HealthCheckDTO> newHealthCheckList) {
        try {

            ObjectMapper mapper = new ObjectMapper(); //nesuprantu iki galo, kaip cia tie mapperiai veikia, reiktu tutorialo
            mapper.registerModule(new JavaTimeModule());

            if(outputFile.length() > 0){
                System.out.println("Output file length is " + outputFile.length());

                List<HealthCheckDTO> allHealthChecks = new ArrayList<>();
                allHealthChecks = mapper.readValue(outputFile, new TypeReference<List<HealthCheckDTO>>() {}); //buddy, wth is this shit
                allHealthChecks.addAll(newHealthCheckList);

                FileOutputStream outputStream = new FileOutputStream(outputFile);

                mapper.writeValue(outputStream, allHealthChecks);
                outputStream.close();
            }
            else {
                System.out.println("Output file length is " + outputFile.length());

                FileOutputStream outputStream = new FileOutputStream(outputFile);

                mapper.writeValue(outputStream, newHealthCheckList);
                outputStream.close();
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public List<HealthCheckDTO> getFromStorage() {
        List<HealthCheckDTO> storedHealthChecks = new ArrayList<>();
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());

            if(outputFile.length() > 0){
                storedHealthChecks = mapper.readValue(outputFile, new TypeReference<List<HealthCheckDTO>>() {});
                return storedHealthChecks;
            }
            else {
                return storedHealthChecks;
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return storedHealthChecks;
    }

    public void clearStorage() {
        try{
            FileOutputStream outputStream = new FileOutputStream(outputFile);
            outputStream.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
