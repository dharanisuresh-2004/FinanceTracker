package com.example.financetracker.service;

import com.example.financetracker.entity.Transactions;
import com.example.financetracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionsService {

    @Autowired
    private TransactionRepository transactionRepository;

    // Get all transactions
    public List<Transactions> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Get transactions by user id
    public List<Transactions> getTransactionsByUser(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    // Save a new transaction
    public Transactions saveTransaction(Transactions transaction) {
        return transactionRepository.save(transaction);
    }

    // Delete a transaction by id
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    // Update a transaction by id
    public Transactions updateTransaction(Long id, Transactions updated) {
        Transactions existing = transactionRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(updated.getTitle());
            existing.setAmount(updated.getAmount());
            existing.setType(updated.getType());
            existing.setDate(updated.getDate());
            existing.setDescription(updated.getDescription());
            existing.setCategory(updated.getCategory());
            return transactionRepository.save(existing);
        }

        return null;
    }
}