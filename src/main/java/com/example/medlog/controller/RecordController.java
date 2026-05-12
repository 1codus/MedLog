package com.example.medlog.controller;

import com.example.medlog.dto.*;
import com.example.medlog.service.RecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RecordController {

    private final RecordService recordService;

    // ==================== [약 복용 기록] ====================
    @PostMapping("/records")
    public ResponseEntity<Long> createRecord(@RequestBody RecordRequest request) {
        return ResponseEntity.ok(recordService.saveRecord(request));
    }

    @GetMapping("/records")
    public ResponseEntity<List<RecordResponse>> getRecords(@RequestParam(required = false) LocalDate date) {
        if (date != null) {
            return ResponseEntity.ok(recordService.getRecordsByDate(date));
        }
        return ResponseEntity.ok(recordService.getAllRecords());
    }

    @PutMapping("/records/{id}")
    public ResponseEntity<Void> updateRecord(@PathVariable Long id, @RequestBody RecordRequest request) {
        recordService.updateRecord(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/records/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        recordService.deleteRecord(id);
        return ResponseEntity.ok().build();
    }

    // ==================== [증상 기록] ====================
    @PostMapping("/symptoms")
    public ResponseEntity<Long> createSymptom(@RequestBody SymptomRequest request) {
        return ResponseEntity.ok(recordService.saveSymptom(request));
    }

    @GetMapping("/symptoms")
    public ResponseEntity<List<SymptomResponse>> getSymptoms() {
        return ResponseEntity.ok(recordService.getAllSymptoms());
    }

    @PutMapping("/symptoms/{id}")
    public ResponseEntity<Void> updateSymptom(@PathVariable Long id, @RequestBody SymptomRequest request) {
        recordService.updateSymptom(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/symptoms/{id}")
    public ResponseEntity<Void> deleteSymptom(@PathVariable Long id) {
        recordService.deleteSymptom(id);
        return ResponseEntity.ok().build();
    }
}