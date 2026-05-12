package com.example.medlog.dto;

import com.example.medlog.domain.MedicationRecord;
import com.example.medlog.domain.TimeOfDay;
import lombok.Getter;

@Getter
public class RecordResponse {
    private Long id;
    private String recordDate;
    private Long medicineId;
    private String medicineName;
    private TimeOfDay timeOfDay;
    private String takenTime;
    private Integer pillCount;

    public RecordResponse(MedicationRecord record) {
        this.id = record.getId();
        this.recordDate = record.getRecordDate().toString();
        this.medicineId = record.getMedicine().getId();
        this.medicineName = record.getMedicine().getName();
        this.timeOfDay = record.getTimeOfDay();
        this.takenTime = record.getTakenTime().toString().substring(0, 5);
        this.pillCount = record.getPillCount();
    }
}