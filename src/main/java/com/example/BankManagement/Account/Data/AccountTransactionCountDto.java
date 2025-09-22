package com.example.BankManagement.Account.Data;

import java.time.LocalDate;

public class AccountTransactionCountDto {
    private Long accountId;
    private LocalDate openedDate;
    private Long transactionCount;

    public AccountTransactionCountDto() {
    }

    public AccountTransactionCountDto(Long accountId, LocalDate openedDate, Long transactionCount) {
        this.accountId = accountId;
        this.openedDate = openedDate;
        this.transactionCount = transactionCount;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public void setOpenedDate(LocalDate openedDate) {
        this.openedDate = openedDate;
    }

    public Long getTransactionCount() {
        return transactionCount;
    }

    public void setTransactionCount(Long transactionCount) {
        this.transactionCount = transactionCount;
    }
}
