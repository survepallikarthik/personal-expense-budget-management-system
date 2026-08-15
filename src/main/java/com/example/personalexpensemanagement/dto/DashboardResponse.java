package com.example.personalexpensemanagement.dto;

import com.example.personalexpensemanagement.entity.Expense;
import com.example.personalexpensemanagement.entity.Income;

import java.util.List;
import java.util.Map;

public class DashboardResponse {

    private Double totalIncome;
    private Double totalExpenses;
    private Double balance;
    private Double monthlyBudget;
    private Double remainingBudget;
    private Map<String, Double> categoryWiseExpenses;
    private List<Object> recentTransactions;

    public Double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(Double totalIncome) {
        this.totalIncome = totalIncome;
    }

    public Double getTotalExpenses() {
        return totalExpenses;
    }

    public void setTotalExpenses(Double totalExpenses) {
        this.totalExpenses = totalExpenses;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getMonthlyBudget() {
        return monthlyBudget;
    }

    public void setMonthlyBudget(Double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    public Double getRemainingBudget() {
        return remainingBudget;
    }

    public void setRemainingBudget(Double remainingBudget) {
        this.remainingBudget = remainingBudget;
    }

    public Map<String, Double> getCategoryWiseExpenses() {
        return categoryWiseExpenses;
    }

    public void setCategoryWiseExpenses(Map<String, Double> categoryWiseExpenses) {
        this.categoryWiseExpenses = categoryWiseExpenses;
    }

    public List<Object> getRecentTransactions() {
        return recentTransactions;
    }

    public void setRecentTransactions(List<Object> recentTransactions) {
        this.recentTransactions = recentTransactions;
    }
}