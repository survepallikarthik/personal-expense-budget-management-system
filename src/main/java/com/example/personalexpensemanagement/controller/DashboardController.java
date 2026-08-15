package com.example.personalexpensemanagement.controller;

import com.example.personalexpensemanagement.dto.DashboardResponse;
import com.example.personalexpensemanagement.entity.Budget;
import com.example.personalexpensemanagement.entity.Expense;
import com.example.personalexpensemanagement.entity.Income;
import com.example.personalexpensemanagement.repository.BudgetRepository;
import com.example.personalexpensemanagement.repository.ExpenseRepository;
import com.example.personalexpensemanagement.repository.IncomeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ExpenseRepository expenseRepository;
    private final IncomeRepository incomeRepository;
    private final BudgetRepository budgetRepository;

    public DashboardController(
            ExpenseRepository expenseRepository,
            IncomeRepository incomeRepository,
            BudgetRepository budgetRepository) {
        this.expenseRepository = expenseRepository;
        this.incomeRepository = incomeRepository;
        this.budgetRepository = budgetRepository;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<DashboardResponse> getDashboard(
            @PathVariable Long userId) {

        List<Expense> expenses = expenseRepository.findByUserId(userId);
        List<Income> incomes = incomeRepository.findByUserId(userId);

        double totalIncome = incomes.stream()
                .mapToDouble(Income::getAmount)
                .sum();

        double totalExpenses = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        double balance = totalIncome - totalExpenses;

        LocalDate today = LocalDate.now();

        Optional<Budget> budgetOptional =
                budgetRepository.findByUserIdAndMonthAndYear(
                        userId,
                        today.getMonthValue(),
                        today.getYear()
                );

        double monthlyBudget = budgetOptional
                .map(Budget::getAmount)
                .orElse(0.0);

        double remainingBudget = monthlyBudget - totalExpenses;

        Map<String, Double> categoryWiseExpenses =
                expenses.stream()
                        .collect(Collectors.groupingBy(
                                Expense::getCategory,
                                Collectors.summingDouble(Expense::getAmount)
                        ));

        List<Object> recentTransactions = new ArrayList<>();

        recentTransactions.addAll(expenses);
        recentTransactions.addAll(incomes);

        recentTransactions = recentTransactions.stream()
                .sorted((a, b) -> {
                    LocalDate dateA = getDate(a);
                    LocalDate dateB = getDate(b);
                    return dateB.compareTo(dateA);
                })
                .limit(10)
                .collect(Collectors.toList());

        DashboardResponse response = new DashboardResponse();

        response.setTotalIncome(totalIncome);
        response.setTotalExpenses(totalExpenses);
        response.setBalance(balance);
        response.setMonthlyBudget(monthlyBudget);
        response.setRemainingBudget(remainingBudget);
        response.setCategoryWiseExpenses(categoryWiseExpenses);
        response.setRecentTransactions(recentTransactions);

        return ResponseEntity.ok(response);
    }

    private LocalDate getDate(Object transaction) {

        if (transaction instanceof Expense) {
            return ((Expense) transaction).getDate();
        }

        if (transaction instanceof Income) {
            return ((Income) transaction).getDate();
        }

        return LocalDate.MIN;
    }
}