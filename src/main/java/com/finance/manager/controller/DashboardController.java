package com.finance.manager.controller;

import com.finance.manager.model.Category;
import com.finance.manager.model.Transaction;
import com.finance.manager.model.Transaction.TransactionType;
import com.finance.manager.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {
    
    @Autowired
    private TransactionService service;
    
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalIncome", service.getTotalIncome());
        model.addAttribute("totalExpense", service.getTotalExpense());
        model.addAttribute("balance", service.getBalance());
        model.addAttribute("recentTransactions", service.getRecentTransactions());
        return "dashboard";
    }
    
    @GetMapping("/add-transaction")
    public String showAddTransactionForm(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("categories", Category.values());
        model.addAttribute("types", TransactionType.values());
        return "add-transaction";
    }
    
    @PostMapping("/add-transaction")
    public String addTransaction(@Valid @ModelAttribute Transaction transaction, 
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", Category.values());
            model.addAttribute("types", TransactionType.values());
            return "add-transaction";
        }
        service.saveTransaction(transaction);
        return "redirect:/";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        service.deleteTransaction(id);
        return "redirect:/";
    }
}