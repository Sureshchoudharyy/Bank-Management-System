package com.example.BankManagement.Account.Entity;

import com.example.BankManagement.Account.Constants.AccountType;
import com.example.BankManagement.Branch.Entity.Branch;
import com.example.BankManagement.Customer.Entity.Customer;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @ManyToOne
    @JoinColumn(name = "customer_id", unique = true)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "branch_id", unique = true)
    private Branch branch;

    @Column
    @Enumerated(EnumType.STRING)
    private AccountType accountType;
    @Column
    private Double balance;
    private LocalDate openedDate;

    public Account() {
    }

    public Account(Long accountId, AccountType accountType, Double balance, LocalDate openedDate, Customer customer, Branch branch) {
        this.accountId = accountId;
        this.accountType = accountType;
        this.balance = balance;
        this.openedDate = openedDate;
        this.customer = customer;
        this.branch = branch;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public void setOpenedDate(LocalDate openedDate) {
        this.openedDate = openedDate;
    }
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }
}
