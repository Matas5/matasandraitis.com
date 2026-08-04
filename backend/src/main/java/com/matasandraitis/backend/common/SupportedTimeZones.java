package com.matasandraitis.backend.common;

import lombok.Getter;

import java.time.ZoneId;

@Getter

public enum SupportedTimeZones {
    // dvi enum konstantos, kas skliausteliuose - pacallina konstruktoriu
    LITHUANIA(ZoneId.of("Europe/Vilnius")),
    NEW_YORK(ZoneId.of("America/New_York"));

    private ZoneId zoneId;

    SupportedTimeZones(ZoneId zoneId) {
        this.zoneId = zoneId;
    }
}
