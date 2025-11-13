package com.expense.tracker.service;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.User;
import com.expense.tracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public Expense createExpense(String description, BigDecimal amount, String category, LocalDateTime date, User user) {
        Expense expense = new Expense(description, amount, category, date, user);
        return expenseRepository.save(expense);
    }
    
    public List<Expense> getAllExpensesByUser(User user) {
        return expenseRepository.findByUser(user);
    }
    
    public List<Expense> getExpensesByUserAndDateRange(User user, LocalDateTime startDate, LocalDateTime endDate) {
        return expenseRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
    
    public List<Expense> getExpensesByUserAndCategory(User user, String category) {
        return expenseRepository.findByUserAndCategory(user, category);
    }
    
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }
    
    public Expense updateExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
    
    public BigDecimal getTotalExpensesByUser(User user) {
        List<Expense> expenses = expenseRepository.findByUser(user);
        return expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}