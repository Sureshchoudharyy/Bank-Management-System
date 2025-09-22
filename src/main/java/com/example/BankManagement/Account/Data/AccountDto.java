package com.example.BankManagement.Account.Data;

import com.example.BankManagement.Account.Constants.AccountType;

import java.time.LocalDate;

public class AccountDto {
    private Long accountId;
    private Long customerId;
    private Long branchId;
    private AccountType accountType;
    private Double balance;
    private LocalDate openedDate;

    public AccountDto() {
    }

    public AccountDto(Long accountId, Long customerId, Long branchId, AccountType accountType, Double balance, LocalDate openedDate) {
        this.accountId = accountId;
        this.customerId = customerId;
        this.branchId = branchId;
        this.accountType = accountType;
        this.balance = balance;
        this.openedDate = openedDate;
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

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }
}
