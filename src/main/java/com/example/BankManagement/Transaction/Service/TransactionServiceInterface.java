package com.example.BankManagement.Transaction.Service;

import com.example.BankManagement.Transaction.Data.MonthlyTransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionAccountDto;
import com.example.BankManagement.Transaction.Data.TransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionsTransferBtwAccountsDto;
import com.example.BankManagement.Transaction.Entity.Transaction;

import java.util.List;

public interface TransactionServiceInterface {

    Transaction create(Transaction t);

    Transaction update(Long id, Transaction t);

    Transaction delete(Long id);

    List<TransactionDto> findAll();

    TransactionDto findById(Long id);

    List<TransactionAccountDto> findAvgAccountTransaction();

    List<TransactionsTransferBtwAccountsDto> findTransactionsTransferBtwAccounts(Long amount);

    List<MonthlyTransactionDto> findMonthlyDeposit(String txnType);
}
