package com.example.BankManagement.Account.Repository;

import com.example.BankManagement.Account.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountJpaRepo extends JpaRepository<Account,Long> {
}
