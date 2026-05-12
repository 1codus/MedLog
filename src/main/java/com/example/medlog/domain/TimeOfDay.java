package com.example.medlog.domain;

public enum TimeOfDay {
    MORNING("아침"), LUNCH("점심"), DINNER("저녁");
    private final String description;
    TimeOfDay(String description) { this.description = description; }
    public String getDescription() { return description; }
}