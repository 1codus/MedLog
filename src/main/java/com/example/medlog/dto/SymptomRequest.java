package com.example.medlog.dto;

import com.example.medlog.domain.TimeOfDay;
import com.example.medlog.domain.TremorLevel;
import com.example.medlog.domain.WalkingStatus;
import lombok.Getter;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class SymptomRequest {
    private LocalDate recordDate;
    private TimeOfDay timeOfDay;
    private String timing; // BEFORE or AFTER
    private LocalDateTime logTime;
    private TremorLevel tremorLevel;
    private WalkingStatus walkingStatus;
    private String memo;
}