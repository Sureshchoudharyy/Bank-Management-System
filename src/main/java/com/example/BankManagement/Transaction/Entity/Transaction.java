package com.example.BankManagement.Transaction.Entity;

import com.example.BankManagement.Account.Entity.Account;
import com.example.BankManagement.Transaction.Constants.Type;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long txnId;
    @Column
    private Double amount;
    @Column
    @Enumerated(EnumType.STRING)
    private Type type;
    @Column
    private LocalDate txnDate;

    @ManyToOne
    @JoinColumn(name = "account_id", unique = true)
    private Account account;

    public Transaction() {
    }

    public Transaction(Long txnId, Double amount, Type type, LocalDate txnDate, Account account) {
        this.txnId = txnId;
        this.amount = amount;
        this.type = type;
        this.txnDate = txnDate;
        this.account = account;
    }

    public Long getTxnId() {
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

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
}
