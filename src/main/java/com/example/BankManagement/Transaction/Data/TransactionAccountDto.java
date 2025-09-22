package com.example.BankManagement.Transaction.Data;

import com.example.BankManagement.Account.Constants.AccountType;

public class TransactionAccountDto {
    private AccountType accountType;
    private Double avgTransactionAmount;

    public TransactionAccountDto() {
    }

    public TransactionAccountDto(AccountType accountType, Double avgTransactionAmount) {
        this.accountType = accountType;
        this.avgTransactionAmount = avgTransactionAmount;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public Double getAvgTransactionAmount() {
        return avgTransactionAmount;
    }

    public void setAvgTransactionAmount(Double avgTransactionAmount) {
        this.avgTransactionAmount = avgTransactionAmount;
    }
}
