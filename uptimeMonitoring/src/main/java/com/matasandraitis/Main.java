package com.matasandraitis;

public class Main {
    static void main() {
        schedulerService scheduler = new schedulerService();
        scheduler.scheduleHealthChecks(5000);
    }
}
