package com.finance.finance_dashboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.finance.finance_dashboard.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

    User findByEmail(String email); // ✅ ONLY THIS METHOD

}