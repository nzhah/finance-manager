package com.finance.manager.repository;

import com.finance.manager.model.Transaction;
import com.finance.manager.model.Transaction.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByType(TransactionType type);
    
    List<Transaction> findByDateBetween(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = :type")
    Double sumByType(TransactionType type);
    
    List<Transaction> findTop10ByOrderByDateDesc();
}