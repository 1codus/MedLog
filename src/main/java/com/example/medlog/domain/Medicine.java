package com.example.medlog.domain;

import lombok.Setter;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicines")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;       // 약 이름

    @Column(length = 50)
    private String dosage;     // 1회 복용량 (예: 1정)

    @Column(length = 500)
    private String description;

    @Builder
    public Medicine(String name, String dosage, String description) {
        this.name = name;
        this.dosage = dosage;
        this.description = description;
    }
}