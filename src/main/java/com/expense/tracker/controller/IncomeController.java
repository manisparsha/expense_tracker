package com.expense.tracker.controller;

import com.expense.tracker.entity.Income;
import com.expense.tracker.entity.User;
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
@RequestMapping("/api/incomes")
@CrossOrigin(origins = "http://localhost:3000")
public class IncomeController {
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping
    public ResponseEntity<?> createIncome(@RequestBody Map<String, Object> incomeRequest) {
        try {
            Long userId = Long.valueOf(incomeRequest.get("userId").toString());
            String source = incomeRequest.get("source").toString();
            BigDecimal amount = new BigDecimal(incomeRequest.get("amount").toString());
            String dateString = incomeRequest.get("date").toString();
            LocalDateTime date = LocalDateTime.parse(dateString);
            
            Optional<User> userOptional = userService.findByUsername(userId.toString());
            if (!userOptional.isPresent()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "User not found");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            User user = userOptional.get();
            Income income = incomeService.createIncome(source, amount, date, user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Income created successfully");
            response.put("income", income);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error creating income: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getIncomesByUser(@PathVariable Long userId) {
        Optional<User> userOptional = userService.findByUsername(userId.toString());
        if (!userOptional.isPresent()) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "User not found");
            return ResponseEntity.badRequest().body(errorResponse);
        }
        
        User user = userOptional.get();
        List<Income> incomes = incomeService.getAllIncomesByUser(user);
        return ResponseEntity.ok(incomes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getIncomeById(@PathVariable Long id) {
        Optional<Income> income = incomeService.getIncomeById(id);
        if (income.isPresent()) {
            return ResponseEntity.ok(income.get());
        } else {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Income not found");
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateIncome(@PathVariable Long id, @RequestBody Map<String, Object> incomeRequest) {
        try {
            Optional<Income> incomeOptional = incomeService.getIncomeById(id);
            if (!incomeOptional.isPresent()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Income not found");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Income income = incomeOptional.get();
            income.setSource(incomeRequest.get("source").toString());
            income.setAmount(new BigDecimal(incomeRequest.get("amount").toString()));
            income.setDate(LocalDateTime.parse(incomeRequest.get("date").toString()));
            
            Income updatedIncome = incomeService.updateIncome(income);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Income updated successfully");
            response.put("income", updatedIncome);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error updating income: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteIncome(@PathVariable Long id) {
        try {
            incomeService.deleteIncome(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Income deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error deleting income: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}