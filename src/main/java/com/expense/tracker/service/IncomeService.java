package com.expense.tracker.service;

import com.expense.tracker.entity.Income;
import com.expense.tracker.entity.User;
import com.expense.tracker.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class IncomeService {
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    public Income createIncome(String source, BigDecimal amount, LocalDateTime date, User user) {
        Income income = new Income(source, amount, date, user);
        return incomeRepository.save(income);
    }
    
    public List<Income> getAllIncomesByUser(User user) {
        return incomeRepository.findByUser(user);
    }
    
    public List<Income> getIncomesByUserAndDateRange(User user, LocalDateTime startDate, LocalDateTime endDate) {
        return incomeRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
    
    public Optional<Income> getIncomeById(Long id) {
        return incomeRepository.findById(id);
    }
    
    public Income updateIncome(Income income) {
        return incomeRepository.save(income);
    }
    
    public void deleteIncome(Long id) {
        incomeRepository.deleteById(id);
    }
    
    public BigDecimal getTotalIncomeByUser(User user) {
        List<Income> incomes = incomeRepository.findByUser(user);
        return incomes.stream()
                .map(Income::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}