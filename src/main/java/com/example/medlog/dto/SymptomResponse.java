package com.example.medlog.dto;

import com.example.medlog.domain.*;
import lombok.Getter;

@Getter
public class SymptomResponse {
    private Long id;
    private String recordDate;
    private TimeOfDay timeOfDay;
    private String timeOfDayDesc;
    private String timing;
    private String logTime;
    private TremorLevel tremorLevel;
    private WalkingStatus walkingStatus;
    private String memo;

    public SymptomResponse(SymptomLog log) {
        this.id = log.getId();
        this.recordDate = log.getRecordDate().toString();
        this.timeOfDay = log.getTimeOfDay();
        this.timeOfDayDesc = log.getTimeOfDay().getDescription();
        this.timing = log.getTiming();
        this.logTime = log.getLogTime().toString().substring(11, 16);
        this.tremorLevel = log.getTremorLevel();
        this.walkingStatus = log.getWalkingStatus();
        this.memo = log.getMemo() == null ? "" : log.getMemo();
    }
}