package com.example.medlog.repository;

import com.example.medlog.domain.SymptomLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SymptomLogRepository extends JpaRepository<SymptomLog, Long> {
    // 옛날에 쓰던 findByMedicationRecordId... 어쩌고 하는 명령어는
    // 이제 필요 없으니 싹 지웠습니다!
}