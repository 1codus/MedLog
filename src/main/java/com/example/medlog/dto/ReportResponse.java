package com.example.medlog.dto;

import lombok.Builder;
import lombok.Getter;
import java.util.List;

@Getter
@Builder
public class ReportResponse {
    private String date;         // 날짜
    private String timeOfDay;    // 아침/점심/저녁
    private String medName;      // 약 이름
    private String takenTime;    // 복용 시간
    private List<SymptomDetail> symptoms; // 그 약을 먹고 기록한 증상들

    @Getter
    @Builder
    public static class SymptomDetail {
        private String logTime;      // 증상 기록 시간
        private String timePassed;   // 약 먹고 흐른 시간 (분)
        private String tremor;       // 떨림 정도
        private String walking;      // 걷기 상태
        private String memo;         // 메모
    }
}