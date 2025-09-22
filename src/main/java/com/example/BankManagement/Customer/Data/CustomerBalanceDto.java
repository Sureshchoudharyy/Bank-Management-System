package com.example.BankManagement.Customer.Data;

public class CustomerBalanceDto {
    private Long customerId;
    private String customerName;
    private Double totalBalance;

    public CustomerBalanceDto() {
    }

    public CustomerBalanceDto(Long customerId, String customerName, Double totalBalance) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.totalBalance = totalBalance;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getTotalBalance() {
        return totalBalance;
    }

    public void setTotalBalance(Double totalBalance) {
        this.totalBalance = totalBalance;
    }
}
