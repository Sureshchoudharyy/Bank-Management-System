package com.example.BankManagement.Loan.Data;

import com.example.BankManagement.Loan.Constants.Status;
import jakarta.persistence.*;

import java.time.LocalDate;

public class LoanDto {
    private Long loanId;
    private Long customerId;
    private Long branchId;
    private Double amount;
    private Double interestRate;
    private LocalDate startDate;
    private LocalDate endDate;
    private Status status;

    public LoanDto() {
    }

    public LoanDto(Long loanId, Long customerId, Long branchId, Double amount, Double interestRate, LocalDate startDate, LocalDate endDate, Status status) {
        this.loanId = loanId;
        this.customerId = customerId;
        this.branchId = branchId;
        this.amount = amount;
        this.interestRate = interestRate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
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
