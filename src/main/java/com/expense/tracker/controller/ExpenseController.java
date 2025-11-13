package com.expense.tracker.controller;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.User;
import com.expense.tracker.service.ExpenseService;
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
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "http://localhost:3000")
public class ExpenseController {
    
    @Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping
    public ResponseEntity<?> createExpense(@RequestBody Map<String, Object> expenseRequest) {
        try {
            Long userId = Long.valueOf(expenseRequest.get("userId").toString());
            String description = expenseRequest.get("description").toString();
            BigDecimal amount = new BigDecimal(expenseRequest.get("amount").toString());
            String category = expenseRequest.get("category").toString();
            String dateString = expenseRequest.get("date").toString();
            LocalDateTime date = LocalDateTime.parse(dateString);
            
            Optional<User> userOptional = userService.findByUsername(userId.toString());
            if (!userOptional.isPresent()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "User not found");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            User user = userOptional.get();
            Expense expense = expenseService.createExpense(description, amount, category, date, user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Expense created successfully");
            response.put("expense", expense);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error creating expense: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getExpensesByUser(@PathVariable Long userId) {
        Optional<User> userOptional = userService.findByUsername(userId.toString());
        if (!userOptional.isPresent()) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "User not found");
            return ResponseEntity.badRequest().body(errorResponse);
        }
        
        User user = userOptional.get();
        List<Expense> expenses = expenseService.getAllExpensesByUser(user);
        return ResponseEntity.ok(expenses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getExpenseById(@PathVariable Long id) {
        Optional<Expense> expense = expenseService.getExpenseById(id);
        if (expense.isPresent()) {
            return ResponseEntity.ok(expense.get());
        } else {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Expense not found");
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateExpense(@PathVariable Long id, @RequestBody Map<String, Object> expenseRequest) {
        try {
            Optional<Expense> expenseOptional = expenseService.getExpenseById(id);
            if (!expenseOptional.isPresent()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Expense not found");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Expense expense = expenseOptional.get();
            expense.setDescription(expenseRequest.get("description").toString());
            expense.setAmount(new BigDecimal(expenseRequest.get("amount").toString()));
            expense.setCategory(expenseRequest.get("category").toString());
            expense.setDate(LocalDateTime.parse(expenseRequest.get("date").toString()));
            
            Expense updatedExpense = expenseService.updateExpense(expense);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Expense updated successfully");
            response.put("expense", updatedExpense);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error updating expense: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpense(@PathVariable Long id) {
        try {
            expenseService.deleteExpense(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Expense deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error deleting expense: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}