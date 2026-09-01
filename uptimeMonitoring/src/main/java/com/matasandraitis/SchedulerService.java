package com.matasandraitis;

import com.matasandraitis.dataTypes.HealthCheckDTO;

import java.util.*;

import static com.matasandraitis.HealthChecker.doHealthCheck;
import static com.matasandraitis.HealthChecker.postHealthCheck;
import static com.matasandraitis.LocalDataStorage.*;

public class SchedulerService {
    private static boolean wasDownFlag = false;

    private static List<HealthCheckDTO> healthCheckList = new ArrayList<>();

    private static int counter = 0;

    static Date date = new Date(); // po to gal padaryt, kad nuo 12h kazkaip skaiciuotu ar kazkas tokio

    LocalDataStorage dataStorage = getInstance();

    TimerTask healthCheck = new TimerTask() {
        public void run() {
            System.out.println("Time right now is: " + System.currentTimeMillis());
            counter++;

            healthCheckList = doHealthCheck(); // trys values (backend frontend ir database)

            for(HealthCheckDTO healthCheckDTO : healthCheckList){
                System.out.println(healthCheckDTO.returnStringValue());

                if(!healthCheckDTO.getHealthy()){
                    wasDownFlag = true;
                }
            }
            System.out.println(wasDownFlag);
            System.out.println("\n\n\n");

            if(wasDownFlag){
                dataStorage.addToStorage(healthCheckList);
                wasDownFlag = false;
            } else {
                healthCheckList.addAll(dataStorage.getFromStorage());
                if(postHealthCheck(healthCheckList).equals("201")){
                    dataStorage.clearStorage();
                    wasDownFlag = false;
                } else {
                    cancel();
                }
            }
        }
    };

    public void scheduleHealthChecks(long interval){
        Timer timer = new Timer();

        timer.scheduleAtFixedRate(healthCheck, date, interval);
    }

}
