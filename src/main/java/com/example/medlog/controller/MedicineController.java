package com.example.medlog.controller;

import com.example.medlog.domain.Medicine;
import com.example.medlog.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineRepository medicineRepository;

    @PostMapping
    public ResponseEntity<Medicine> create(@RequestBody Medicine medicine) {
        return ResponseEntity.ok(medicineRepository.save(medicine));
    }

    @GetMapping
    public ResponseEntity<List<Medicine>> findAll() {
        return ResponseEntity.ok(medicineRepository.findAll());
    }

    // 약 정보 수정
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Medicine> update(@PathVariable Long id, @RequestBody Medicine request) {
        Medicine medicine = medicineRepository.findById(id).orElseThrow();
        medicine.setName(request.getName());
        medicine.setDosage(request.getDosage());
        return ResponseEntity.ok(medicine);
    }

    // 약 정보 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        medicineRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}