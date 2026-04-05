package com.finance.finance_dashboard.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.finance.finance_dashboard.model.FinancialRecord;
import com.finance.finance_dashboard.model.RecordType;
import com.finance.finance_dashboard.model.User;
import com.finance.finance_dashboard.service.FinancialRecordService;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService service;

    @PostMapping
    public FinancialRecord createRecord(@RequestBody FinancialRecord record) {
        return service.createRecord(record);
    }

    @GetMapping
    public List<FinancialRecord> getAllRecords() {
        return service.getAllRecords();
    }

    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id, @RequestBody User user) {
        service.deleteRecord(id, user);
        return "Record Deleted";
    }

    @GetMapping("/user/{userId}")
    public List<FinancialRecord> getRecordByUsers(@PathVariable Long userId) {
        return service.getRecordsByUser(userId);
    }

    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@PathVariable Long id, @RequestBody FinancialRecord record) {
        return service.updateRecord(id, record);
    }

    @GetMapping("/balance/{userId}")
    public double getBalance(@PathVariable Long userId) {
        return service.calculateBalance(userId);
    }

    @GetMapping("/income/{userId}")
    public double getTotalIncome(@PathVariable Long userId) {
        return service.getTotalIncome(userId);
    }

    @GetMapping("/expense/{userId}")
    public double getTotalExpense(@PathVariable Long userId) {
        return service.getTotalExpense(userId);
    }

    @GetMapping("/category")
    public List<FinancialRecord> getByCategory(@RequestParam String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/recordtype")
    public List<FinancialRecord> getByType(@RequestParam RecordType type) {
        return service.getByType(type);
    }

    @GetMapping("/category-summary/{userId}")
    public Map<String, Double> getCategorySummary(@PathVariable Long userId) {
        return service.getCategorySummary(userId);
    }

    @GetMapping("/date")
    public List<FinancialRecord> getByDate(@RequestParam String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/recent")
    public List<FinancialRecord> getRecentRecords() {
        return service.getRecentRecords();
    }

    @GetMapping("/monthly-summary/{userId}")
    public Map<Integer, Double> getMonthlySummary(@PathVariable Long userId) {
        return service.getMonthlySummary(userId);
    }
}