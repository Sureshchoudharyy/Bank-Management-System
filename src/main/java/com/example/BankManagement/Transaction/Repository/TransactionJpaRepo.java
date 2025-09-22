package com.example.BankManagement.Transaction.Repository;

import com.example.BankManagement.Transaction.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionJpaRepo extends JpaRepository<Transaction,Long> {
}
