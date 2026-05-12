package com.example.medlog.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "medication_records")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MedicationRecord {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medicine_id", nullable = false)
    private Medicine medicine;

    @Column(nullable = false)
    private LocalDate recordDate; // 복용 날짜

    @Enumerated(EnumType.STRING)
    @Column(name = "time_of_day", nullable = false, length = 10)
    private TimeOfDay timeOfDay; // 아침, 점심, 저녁

    @Column(name = "taken_time", nullable = false)
    private LocalTime takenTime; // 약 복용 시간

    @Column(name = "pill_count", nullable = false)
    private Integer pillCount; // 복용 갯수

    @Column(name = "effect_start_time")
    private LocalTime effectStartTime; // 약효 시작 시간

    @Column(name = "effect_end_time")
    private LocalTime effectEndTime; // 약효 종료 시간

    @Builder
    public MedicationRecord(Medicine medicine, LocalDate recordDate, TimeOfDay timeOfDay,
                            LocalTime takenTime, Integer pillCount) {
        this.medicine = medicine;
        this.recordDate = recordDate;
        this.timeOfDay = timeOfDay;
        this.takenTime = takenTime;
        this.pillCount = pillCount;
    }

    // 약효 시간 업데이트 메서드
    public void updateEffectTime(LocalTime startTime, LocalTime endTime) {
        this.effectStartTime = startTime;
        this.effectEndTime = endTime;
    }
}