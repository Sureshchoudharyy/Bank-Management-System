package com.example.BankManagement.Customer.Data;

public class CustomerLoanFdBalanceDto {
    private String customerName;
    private Double loanAmount;
    private Double fdBalance;

    public CustomerLoanFdBalanceDto() {
    }

    public CustomerLoanFdBalanceDto(String customerName, Double loanAmount, Double fdBalance) {
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.fdBalance = fdBalance;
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

    public Double getFdBalance() {
        return fdBalance;
    }

    public void setFdBalance(Double fdBalance) {
        this.fdBalance = fdBalance;
    }
}
