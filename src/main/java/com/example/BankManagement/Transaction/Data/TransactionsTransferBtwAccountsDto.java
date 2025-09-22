package com.example.BankManagement.Transaction.Data;

import com.example.BankManagement.Account.Constants.AccountType;

public class TransactionsTransferBtwAccountsDto {
    private Long transactionId;
    private Double amount;
    private AccountType senderAccount;
    private AccountType receiverAccount;

    public TransactionsTransferBtwAccountsDto() {
    }

    public TransactionsTransferBtwAccountsDto(Long transactionId, Double amount, AccountType senderAccount, AccountType receiverAccount) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public AccountType getSenderAccount() {
        return senderAccount;
    }

    public void setSenderAccount(AccountType senderAccount) {
        this.senderAccount = senderAccount;
    }

    public AccountType getReceiverAccount() {
        return receiverAccount;
    }

    public void setReceiverAccount(AccountType receiverAccount) {
        this.receiverAccount = receiverAccount;
    }
}
