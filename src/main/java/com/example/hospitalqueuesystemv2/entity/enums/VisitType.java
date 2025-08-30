package com.example.hospitalqueuesystemv2.entity.enums;

public enum VisitType {
    CONSULTATION(20), // Maslahat
    CHECKUP(40),      // Ko‘rik
    SURGERY(60);      // Operatsiya

    private final int durationMinutes;

    VisitType(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}

