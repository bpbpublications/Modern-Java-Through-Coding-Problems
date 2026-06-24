package com.learning.java.chapter8.TaskScheduling;

import java.time.LocalDate;

public class Holiday {
    private final String code;        // e.g., "USNY"
    private final String description; // e.g., "Christmas Day"
    private final String country;     // e.g., "US"
    private final LocalDate date;     // e.g., 2025-12-25

    public Holiday(String code, String description, String country, LocalDate date) {
        this.code = code;
        this.description = description;
        this.country = country;
        this.date = date;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }
    public String getCountry() { return country; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return code + " (" + country + "): " + description + " on " + date;
    }
}
