package com.example.medlog.service;

import com.example.medlog.domain.*;
import com.example.medlog.dto.*;
import com.example.medlog.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RecordService {

    private final MedicationRecordRepository recordRepository;
    private final SymptomLogRepository symptomRepository;
    private final MedicineRepository medicineRepository;

    // ==================== [약 복용 기록] ====================
    @Transactional
    public Long saveRecord(RecordRequest request) {
        Medicine medicine = medicineRepository.findById(request.getMedicineId()).orElseThrow();
        MedicationRecord record = MedicationRecord.builder()
                .medicine(medicine)
                .recordDate(request.getRecordDate())
                .timeOfDay(request.getTimeOfDay())
                .takenTime(request.getTakenTime())
                .pillCount(request.getPillCount())
                .build();
        return recordRepository.save(record).getId();
    }

    @Transactional
    public void updateRecord(Long id, RecordRequest request) {
        MedicationRecord record = recordRepository.findById(id).orElseThrow();
        Medicine medicine = medicineRepository.findById(request.getMedicineId()).orElseThrow();
        record.setMedicine(medicine);
        record.setRecordDate(request.getRecordDate());
        record.setTimeOfDay(request.getTimeOfDay());
        record.setTakenTime(request.getTakenTime());
        record.setPillCount(request.getPillCount());
    }

    @Transactional
    public void deleteRecord(Long id) {
        recordRepository.deleteById(id);
    }

    public List<RecordResponse> getRecordsByDate(LocalDate date) {
        return recordRepository.findByRecordDateOrderByTakenTimeDesc(date).stream()
                .map(RecordResponse::new).collect(Collectors.toList());
    }

    public List<RecordResponse> getAllRecords() {
        return recordRepository.findAll(Sort.by(Sort.Direction.DESC, "recordDate", "takenTime")).stream()
                .map(RecordResponse::new).collect(Collectors.toList());
    }

    // ==================== [증상 기록] ====================
    @Transactional
    public Long saveSymptom(SymptomRequest request) {
        SymptomLog log = SymptomLog.builder()
                .recordDate(request.getRecordDate())
                .timeOfDay(request.getTimeOfDay())
                .timing(request.getTiming())
                .logTime(request.getLogTime())
                .tremorLevel(request.getTremorLevel())
                .walkingStatus(request.getWalkingStatus())
                .memo(request.getMemo())
                .build();
        return symptomRepository.save(log).getId();
    }

    @Transactional
    public void updateSymptom(Long id, SymptomRequest request) {
        SymptomLog log = symptomRepository.findById(id).orElseThrow();
        log.setRecordDate(request.getRecordDate());
        log.setTimeOfDay(request.getTimeOfDay());
        log.setTiming(request.getTiming());
        log.setTremorLevel(request.getTremorLevel());
        log.setWalkingStatus(request.getWalkingStatus());
        log.setMemo(request.getMemo());
    }

    @Transactional
    public void deleteSymptom(Long id) {
        symptomRepository.deleteById(id);
    }

    public List<SymptomResponse> getAllSymptoms() {
        return symptomRepository.findAll(Sort.by(Sort.Direction.DESC, "logTime")).stream()
                .map(SymptomResponse::new).collect(Collectors.toList());
    }
}