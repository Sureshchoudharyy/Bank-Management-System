package com.example.BankManagement.Branch.Repository;

import com.example.BankManagement.Branch.Entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchJpaRepo extends JpaRepository<Branch,Long> {
}
