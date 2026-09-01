package com.matasandraitis;

public class Main {
    static void main(String[] args) {
        if(args.length != 1) {
            System.out.println("This program takes exactly one argument (interval of health checks in miliseconds)");
            System.exit(0);
        }
        else {
            try {
                long milliseconds = Long.parseLong(args[0]);
                if(milliseconds < 500){
                    System.out.println("Number of milliseconds must be greater than 500");
                    System.exit(0);
                } else {
                    SchedulerService scheduler = new SchedulerService();
                    scheduler.scheduleHealthChecks(milliseconds);
                }
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
