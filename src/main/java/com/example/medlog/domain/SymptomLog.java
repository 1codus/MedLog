package com.example.medlog.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "symptom_logs")
@Getter @Setter @Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class SymptomLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate recordDate; // 기록 날짜

    @Enumerated(EnumType.STRING)
    private TimeOfDay timeOfDay; // 아침, 점심, 저녁

    private String timing; // "BEFORE"(복용 전), "AFTER"(복용 후)

    private LocalDateTime logTime; // 기록 시간

    @Enumerated(EnumType.STRING)
    private TremorLevel tremorLevel;

    @Enumerated(EnumType.STRING)
    private WalkingStatus walkingStatus;

    private String memo;
}