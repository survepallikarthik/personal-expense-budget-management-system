package com.example.personalexpensemanagement.controller;

import com.example.personalexpensemanagement.dto.IncomeRequest;
import com.example.personalexpensemanagement.entity.Income;
import com.example.personalexpensemanagement.service.IncomeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
public class IncomeController {

    private final IncomeService incomeService;

    public IncomeController(IncomeService incomeService) {
        this.incomeService = incomeService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Income>> getIncome(@PathVariable Long userId) {
        return ResponseEntity.ok(incomeService.getIncome(userId));
    }

    @PostMapping
    public ResponseEntity<Income> createIncome(
            @Valid @RequestBody IncomeRequest request) {
        return ResponseEntity.ok(incomeService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Income> updateIncome(
            @PathVariable Long id,
            @Valid @RequestBody IncomeRequest request) {
        return ResponseEntity.ok(incomeService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteIncome(@PathVariable Long id) {
        incomeService.delete(id);
        return ResponseEntity.ok("Income deleted successfully");
    }
}