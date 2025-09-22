package com.example.BankManagement.Transaction.Service;

import com.example.BankManagement.Exception.DataNotFoundException;
import com.example.BankManagement.Exception.IdNotFoundException;
import com.example.BankManagement.Transaction.Data.MonthlyTransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionAccountDto;
import com.example.BankManagement.Transaction.Data.TransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionsTransferBtwAccountsDto;
import com.example.BankManagement.Transaction.Entity.Transaction;
import com.example.BankManagement.Transaction.Repository.TransactionJdbcRepo;
import com.example.BankManagement.Transaction.Repository.TransactionJpaRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TransactionService implements TransactionServiceInterface{
    @Autowired
    private TransactionJpaRepo jpaRepo;
    @Autowired
    private TransactionJdbcRepo jdbcRepo;

    @Transactional
    public Transaction create(Transaction t){
        return jpaRepo.save(t);
    }

    public Transaction update(Long id,Transaction t){
        Transaction transaction = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Transaction with ID "+id+" not found"));
        transaction.setAmount(t.getAmount());
        transaction.setType(t.getType());
        transaction.setTxnDate(t.getTxnDate());
        jpaRepo.save(transaction);
        return transaction;
    }

    public Transaction delete(Long id){
        Transaction transaction = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Transaction with ID "+id+" not found"));
        jpaRepo.delete(transaction);
        return transaction;
    }

    public List<TransactionDto> findAll(){
        List<TransactionDto> transactions = jdbcRepo.findAll();
        if(transactions==null|| transactions.isEmpty()){
            throw new DataNotFoundException("No transactions found");
        }
        return transactions;
    }

    public TransactionDto findById(Long id) {
        if (id == null) {
            throw new IdNotFoundException("Id cannot be null");
        }

        TransactionDto transaction = jdbcRepo.findById(id);

        if (transaction == null) {
            throw new IdNotFoundException("Transaction with Id: " + id + " not found");
        }

        return transaction;
    }

    public List<TransactionAccountDto> findAvgAccountTransaction(){
        List<TransactionAccountDto> transactionAccounts = jdbcRepo.findAvgAccountTransaction();
        if (transactionAccounts==null|| transactionAccounts.isEmpty()){
            throw new DataNotFoundException("No average transaction amount found for any account type");
        }
        return transactionAccounts;
    }

    public List<TransactionsTransferBtwAccountsDto> findTransactionsTransferBtwAccounts(Long amount){
        if(amount==null){
            throw new DataNotFoundException("Status and Year cannot be null");
        }

        List<TransactionsTransferBtwAccountsDto> transactionsTransferBtwAccounts = jdbcRepo.findTransactionsTransferBtwAccounts(amount);

        if(transactionsTransferBtwAccounts==null|| transactionsTransferBtwAccounts.isEmpty()){
            throw new DataNotFoundException("No transactions found between accounts");
        }
        return transactionsTransferBtwAccounts;
    }

    public List<MonthlyTransactionDto> findMonthlyDeposit(String txnType){
        if(txnType==null){
            throw new DataNotFoundException("Transaction type cannot be null");
        }

        List<MonthlyTransactionDto> monthlyTransactions = jdbcRepo.monthlyDeposit(txnType);

        if(monthlyTransactions==null|| monthlyTransactions.isEmpty()){
            throw new DataNotFoundException("No monthly deposits found");
        }
        return monthlyTransactions;
    }
}