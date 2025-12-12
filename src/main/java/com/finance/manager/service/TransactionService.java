package com.finance.manager.service;

import com.finance.manager.model.Transaction;
import com.finance.manager.model.Transaction.TransactionType;
import com.finance.manager.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {
    
    @Autowired
    private TransactionRepository repository;
    
    public Transaction saveTransaction(Transaction transaction) {
        return repository.save(transaction);
    }
    
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }
    
    public List<Transaction> getRecentTransactions() {
        return repository.findTop10ByOrderByDateDesc();
    }
    
    public Transaction getTransactionById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }
    
    public Double getTotalIncome() {
        Double total = repository.sumByType(TransactionType.INCOME);
        return total != null ? total : 0.0;
    }
    
    public Double getTotalExpense() {
        Double total = repository.sumByType(TransactionType.EXPENSE);
        return total != null ? total : 0.0;
    }
    
    public Double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }
    
    public List<Transaction> getTransactionsByDateRange(LocalDate start, LocalDate end) {
        return repository.findByDateBetween(start, end);
    }
}