package com.example.medlog.domain;

public enum WalkingStatus {
    EASY("쉽다"), NORMAL("보통이다"), HARD("어렵다");
    private final String description;
    WalkingStatus(String description) { this.description = description; }
    public String getDescription() { return description; }
}