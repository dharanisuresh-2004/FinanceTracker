package com.example.financetracker.repository;

import com.example.financetracker.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {
    List<Transactions> findByUserId(Long userId);
}
