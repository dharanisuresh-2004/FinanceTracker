package com.example.financetracker.controller;

import com.example.financetracker.entity.Income;
import com.example.financetracker.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
@CrossOrigin(origins = "http://localhost:5173")
public class IncomeController {

    @Autowired
    private IncomeService incomeService;

    // GET all income records
    @GetMapping
    public List<Income> getAllIncome() {
        return incomeService.getAllIncome();
    }

    // GET income by user id
    @GetMapping("/user/{userId}")
    public List<Income> getIncomeByUser(@PathVariable Long userId) {
        return incomeService.getIncomeByUser(userId);
    }

    // POST - add a new income
    @PostMapping
    public Income createIncome(@RequestBody Income income) {
        return incomeService.saveIncome(income);
    }

    // PUT - update income by id
    @PutMapping("/{id}")
    public Income updateIncome(@PathVariable Long id, @RequestBody Income income) {
        return incomeService.updateIncome(id, income);
    }

    // DELETE - delete income by id
    @DeleteMapping("/{id}")
    public String deleteIncome(@PathVariable Long id) {
        incomeService.deleteIncome(id);
        return "Income deleted successfully";
    }
}