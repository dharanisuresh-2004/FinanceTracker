package com.example.financetracker.controller;

import com.example.financetracker.entity.Transactions;
import com.example.financetracker.service.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {

    @Autowired
    private TransactionsService transactionsService;

    // GET all transactions
    @GetMapping
    public List<Transactions> getAllTransactions() {
        return transactionsService.getAllTransactions();
    }

    // GET transactions by user id
    @GetMapping("/user/{userId}")
    public List<Transactions> getByUser(@PathVariable Long userId) {
        return transactionsService.getTransactionsByUser(userId);
    }

    // POST - create a new transaction
    @PostMapping
    public Transactions createTransaction(@RequestBody Transactions transaction) {
        return transactionsService.saveTransaction(transaction);
    }

    // PUT - update a transaction by id
    @PutMapping("/{id}")
    public Transactions updateTransaction(@PathVariable Long id, @RequestBody Transactions transaction) {
        return transactionsService.updateTransaction(id, transaction);
    }

    // DELETE - delete a transaction by id
    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        transactionsService.deleteTransaction(id);
        return "Transaction deleted successfully";
    }
}