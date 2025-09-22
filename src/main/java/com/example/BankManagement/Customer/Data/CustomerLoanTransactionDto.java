package com.example.BankManagement.Customer.Data;

import java.time.LocalDate;

public class CustomerLoanTransactionDto {
    private String customerName;
    private Double loanAmount;
    private LocalDate lastTransactionDate;

    public CustomerLoanTransactionDto() {
    }

    public CustomerLoanTransactionDto(String customerName, Double loanAmount, LocalDate lastTransactionDate) {
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.lastTransactionDate = lastTransactionDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public LocalDate getLastTransactionDate() {
        return lastTransactionDate;
    }

    public void setLastTransactionDate(LocalDate lastTransactionDate) {
        this.lastTransactionDate = lastTransactionDate;
    }
}
