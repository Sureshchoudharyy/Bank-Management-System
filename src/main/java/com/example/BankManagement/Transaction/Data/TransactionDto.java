package com.example.BankManagement.Transaction.Data;

import com.example.BankManagement.Transaction.Constants.Type;

import java.time.LocalDate;

public class TransactionDto {
    private Long txnId;
    private Long accountId;
    private Double amount;
    private Type type;
    private LocalDate txnDate;
    private Long relatedAccountId;

    public TransactionDto() {
    }

    public TransactionDto(Long txnId, Long accountId, Double amount, Type type, LocalDate txnDate, Long relatedAccountId) {
        this.txnId = txnId;
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
        this.txnDate = txnDate;
        this.relatedAccountId = relatedAccountId;
    }

    public Long getTxnId() {
        if(txnId==0){
            return null;
        }
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public LocalDate getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(LocalDate txnDate) {
        this.txnDate = txnDate;
    }

    public Long getAccountId() {
        if(accountId==0){
            return null;
        }
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getRelatedAccountId() {
        if(relatedAccountId==0){
            return null;
        }
        return relatedAccountId;
    }

    public void setRelatedAccountId(Long relatedAccountId) {
        this.relatedAccountId = relatedAccountId;
    }
}
