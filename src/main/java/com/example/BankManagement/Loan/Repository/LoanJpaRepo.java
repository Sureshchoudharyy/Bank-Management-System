package com.example.BankManagement.Loan.Repository;

import com.example.BankManagement.Loan.Entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanJpaRepo extends JpaRepository<Loan,Long> {
}
