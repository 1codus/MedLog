package com.example.medlog.dto;

import com.example.medlog.domain.TimeOfDay;
import lombok.Getter;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
public class RecordRequest {
    private Long medicineId;
    private LocalDate recordDate;
    private TimeOfDay timeOfDay;
    private LocalTime takenTime;
    private Integer pillCount;
}