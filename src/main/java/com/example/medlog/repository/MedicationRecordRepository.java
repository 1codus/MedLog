package com.example.medlog.repository;

import com.example.medlog.domain.MedicationRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface MedicationRecordRepository extends JpaRepository<MedicationRecord, Long> {
    List<MedicationRecord> findByRecordDateOrderByTakenTimeDesc(LocalDate recordDate);
}