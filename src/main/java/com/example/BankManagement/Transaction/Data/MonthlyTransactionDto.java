package com.example.BankManagement.Transaction.Data;

public class MonthlyTransactionDto {
    private String month;
    private Double totalDeposit;

    public MonthlyTransactionDto() {
    }

    public MonthlyTransactionDto(String month, Double totalDeposit) {
        this.month = month;
        this.totalDeposit = totalDeposit;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Double getTotalDeposit() {
        return totalDeposit;
    }

    public void setTotalDeposit(Double totalDeposit) {
        this.totalDeposit = totalDeposit;
    }
}
