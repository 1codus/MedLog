package com.example.medlog.domain;

public enum TremorLevel {
    HIGH("상"), MEDIUM("중"), LOW("하");
    private final String description;
    TremorLevel(String description) { this.description = description; }
    public String getDescription() { return description; }
}