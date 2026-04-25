package com.example.financetracker.service;

import com.example.financetracker.entity.Income;
import com.example.financetracker.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncomeService {

    @Autowired
    private IncomeRepository incomeRepository;

    // Get all income records
    public List<Income> getAllIncome() {
        return incomeRepository.findAll();
    }

    // Get income records by user id
    public List<Income> getIncomeByUser(Long userId) {
        return incomeRepository.findByUserId(userId);
    }

    // Save a new income record
    public Income saveIncome(Income income) {
        return incomeRepository.save(income);
    }

    // Delete an income record by id
    public void deleteIncome(Long id) {
        incomeRepository.deleteById(id);
    }

    // Update an income record by id
    public Income updateIncome(Long id, Income updated) {
        Income existing = incomeRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setSource(updated.getSource());
            existing.setAmount(updated.getAmount());
            existing.setDate(updated.getDate());
            existing.setDescription(updated.getDescription());
            return incomeRepository.save(existing);
        }

        return null;
    }
}