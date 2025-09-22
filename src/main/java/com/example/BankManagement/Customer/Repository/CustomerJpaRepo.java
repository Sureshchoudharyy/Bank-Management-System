package com.example.BankManagement.Customer.Repository;

import com.example.BankManagement.Customer.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerJpaRepo extends JpaRepository<Customer,Long> {
    List<Customer> findByLastName(String lastName);
}
