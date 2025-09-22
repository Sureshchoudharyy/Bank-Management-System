package com.example.BankManagement.Customer.Data;

public class CustomerAccountDto {
    private String customerName;
    private String accountType;
    private Double balance;

    public CustomerAccountDto() {
    }

    public CustomerAccountDto(String customerName, String accountType, Double balance) {
        this.customerName = customerName;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
