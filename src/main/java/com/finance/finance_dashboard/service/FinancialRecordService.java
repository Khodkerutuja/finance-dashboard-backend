package com.finance.finance_dashboard.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.finance_dashboard.model.FinancialRecord;
import com.finance.finance_dashboard.model.RecordType;
import com.finance.finance_dashboard.model.Role;
import com.finance.finance_dashboard.model.User;
import com.finance.finance_dashboard.repository.FinancialRecordRepository;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository recordRepository;

    // CREATE
    public FinancialRecord createRecord(FinancialRecord record) {

        if (record.getUser().getRole() == Role.VIEWER) {
            throw new RuntimeException("Viewer cannot create records");
        }
    
        if (record.getAmount() == null || record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }
    
        if (record.getUser() == null) {
            throw new RuntimeException("User is required");
        }
    
        return recordRepository.save(record);
    }

    // READ
    public List<FinancialRecord> getAllRecords() {
        return recordRepository.findAll();
    }

    public List<FinancialRecord> getRecordsByUser(Long userId) {
        return recordRepository.findByUserId(userId);
    }

    // UPDATE
    public FinancialRecord updateRecord(Long id, FinancialRecord record) {

        if (record.getUser().getRole() == Role.VIEWER) {
            throw new RuntimeException("Viewer cannot update records");
        }
    
        record.setId(id);
        return recordRepository.save(record);
    }

    // DELETE
    public void deleteRecord(Long id, User user) {

        if (user.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only admin can delete records");
        }
    
        recordRepository.deleteById(id);
    }

    // BALANCE
    public double calculateBalance(Long userId) {
        List<FinancialRecord> records = recordRepository.findByUserId(userId);

        double income = 0;
        double expense = 0;

        for (FinancialRecord r : records) {
            if (r.getType() == RecordType.INCOME) {
                income += r.getAmount();
            } else {
                expense += r.getAmount();
            }
        }

        return income - expense;
    }

    // TOTAL INCOME
    public double getTotalIncome(Long userId) {
        return recordRepository.findByUserId(userId)
                .stream()
                .filter(r -> r.getType() == RecordType.INCOME)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    // TOTAL EXPENSE
    public double getTotalExpense(Long userId) {
        return recordRepository.findByUserId(userId)
                .stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    // FILTERS
    public List<FinancialRecord> getByCategory(String category) {
        return recordRepository.findByCategory(category);
    }

    public List<FinancialRecord> getByType(RecordType type) {
        return recordRepository.findByType(type);
    }

    public List<FinancialRecord> getByDate(LocalDate date) {
        return recordRepository.findByDate(date);
    }

    // CATEGORY SUMMARY
    public Map<String, Double> getCategorySummary(Long userId) {
        List<FinancialRecord> records = recordRepository.findByUserId(userId);

        Map<String, Double> summary = new HashMap<>();

        for (FinancialRecord r : records) {
            summary.put(
                    r.getCategory(),
                    summary.getOrDefault(r.getCategory(), 0.0) + r.getAmount());
        }

        return summary;
    }

    // RECENT RECORDS
    public List<FinancialRecord> getRecentRecords() {
        return recordRepository.findTop5ByOrderByDateDesc();
    }

    public Map<Integer, Double> getMonthlySummary(Long userId){

        List<FinancialRecord> records = recordRepository.findByUserId(userId);
    
        Map<Integer, Double> summary = new HashMap<>();
    
        for(FinancialRecord r : records){
            int month = r.getDate().getMonthValue();
    
            summary.put(
                month,
                summary.getOrDefault(month, 0.0) + r.getAmount()
            );
        }
    
        return summary;
    }
}