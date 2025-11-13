package com.expense.tracker.controller;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.Income;
import com.expense.tracker.entity.User;
import com.expense.tracker.service.ExpenseService;
import com.expense.tracker.service.IncomeService;
import com.expense.tracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:3000")
public class ReportController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private IncomeService incomeService;
    
    @GetMapping("/monthly-summary/{userId}/{year}/{month}")
    public ResponseEntity<?> getMonthlySummary(
            @PathVariable Long userId,
            @PathVariable int year,
            @PathVariable int month) {
        
        try {
            Optional<User> userOptional = userService.findByUsername(userId.toString());
            if (!userOptional.isPresent()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "User not found");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            User user = userOptional.get();
            
            // Calculate date range for the month
            LocalDateTime startDate = LocalDateTime.of(year, month, 1, 0, 0, 0);
            LocalDateTime endDate = startDate.plusMonths(1).minusSeconds(1);
            
            // Get expenses and incomes for the month
            List<Expense> expenses = expenseService.getExpensesByUserAndDateRange(user, startDate, endDate);
            List<Income> incomes = incomeService.getIncomesByUserAndDateRange(user, startDate, endDate);
            
            // Calculate totals
            BigDecimal totalExpenses = expenses.stream()
                    .map(Expense::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            BigDecimal totalIncomes = incomes.stream()
                    .map(Income::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            BigDecimal netBalance = totalIncomes.subtract(totalExpenses);
            
            // Prepare response
            Map<String, Object> report = new HashMap<>();
            report.put("userId", userId);
            report.put("year", year);
            report.put("month", month);
            report.put("totalExpenses", totalExpenses);
            report.put("totalIncomes", totalIncomes);
            report.put("netBalance", netBalance);
            report.put("expenses", expenses);
            report.put("incomes", incomes);
            
            return ResponseEntity.ok(report);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error generating report: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}