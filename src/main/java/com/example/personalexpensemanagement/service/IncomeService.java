package com.example.personalexpensemanagement.service;

import com.example.personalexpensemanagement.dto.IncomeRequest;
import com.example.personalexpensemanagement.entity.Income;
import com.example.personalexpensemanagement.repository.IncomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncomeService {

    private final IncomeRepository incomeRepository;

    public IncomeService(IncomeRepository incomeRepository) {
        this.incomeRepository = incomeRepository;
    }

    public List<Income> getIncome(Long userId) {
        return incomeRepository.findByUserId(userId);
    }

    public Income create(IncomeRequest request) {
        Income income = new Income();
        income.setUserId(request.getUserId());
        income.setAmount(request.getAmount());
        income.setSource(request.getSource());
        income.setDescription(request.getDescription());
        income.setDate(request.getDate());

        return incomeRepository.save(income);
    }

    public Income update(Long id, IncomeRequest request) {
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Income not found"));

        income.setAmount(request.getAmount());
        income.setSource(request.getSource());
        income.setDescription(request.getDescription());
        income.setDate(request.getDate());

        return incomeRepository.save(income);
    }

    public void delete(Long id) {
        if (!incomeRepository.existsById(id)) {
            throw new RuntimeException("Income not found");
        }

        incomeRepository.deleteById(id);
    }
}