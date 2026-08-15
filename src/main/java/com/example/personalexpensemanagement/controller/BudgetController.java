package com.example.personalexpensemanagement.controller;

import com.example.personalexpensemanagement.dto.BudgetRequest;
import com.example.personalexpensemanagement.entity.Budget;
import com.example.personalexpensemanagement.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/budget")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @GetMapping("/{userId}/{month}/{year}")
    public ResponseEntity<?> getBudget(
            @PathVariable Long userId,
            @PathVariable Integer month,
            @PathVariable Integer year) {

        return budgetService.getBudget(userId, month, year)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Budget> createBudget(
            @Valid @RequestBody BudgetRequest request) {
        return ResponseEntity.ok(budgetService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Budget> updateBudget(
            @PathVariable Long id,
            @Valid @RequestBody BudgetRequest request) {
        return ResponseEntity.ok(budgetService.update(id, request));
    }
}