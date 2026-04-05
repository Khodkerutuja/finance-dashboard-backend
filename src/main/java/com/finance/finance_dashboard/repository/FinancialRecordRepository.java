package com.finance.finance_dashboard.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.finance.finance_dashboard.model.FinancialRecord;
import com.finance.finance_dashboard.model.RecordType;

import java.time.LocalDate;
import java.util.List;


public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long >{
     List<FinancialRecord> findByUserId(Long userId);
     List<FinancialRecord> findByCategory(String category);
     List<FinancialRecord> findByType(RecordType type);
     List<FinancialRecord> findByDate(LocalDate date);
     List<FinancialRecord> findTop5ByOrderByDateDesc();
     
}
