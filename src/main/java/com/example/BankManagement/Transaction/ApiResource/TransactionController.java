package com.example.BankManagement.Transaction.ApiResource;

import com.example.BankManagement.Transaction.Data.MonthlyTransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionAccountDto;
import com.example.BankManagement.Transaction.Data.TransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionsTransferBtwAccountsDto;
import com.example.BankManagement.Transaction.Entity.Transaction;
import com.example.BankManagement.Transaction.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public Transaction create(@RequestBody Transaction t){
        return transactionService.create(t);
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id, @RequestBody Transaction t){
        return transactionService.update(id,t);
    }

    @DeleteMapping("/{id}")
    public Transaction delete(@PathVariable Long id){
        return transactionService.delete(id);
    }

    @GetMapping
    public List<TransactionDto> getAllCustomer(){
        return transactionService.findAll();
    }

    @GetMapping("/{id}")
    public TransactionDto getCustomerById(@PathVariable Long id){
        return transactionService.findById(id);
    }

    @GetMapping("/account-avg-transaction")
    public List<TransactionAccountDto> findAvgAccountTransaction(){
        return transactionService.findAvgAccountTransaction();
    }

    @GetMapping("/transaction-btw-accounts")
    public List<TransactionsTransferBtwAccountsDto> findTransactionsTransferBtwAccounts(@RequestParam Long amount){
        return transactionService.findTransactionsTransferBtwAccounts(amount);
    }

    @GetMapping("/monthly-deposit")
    public List<MonthlyTransactionDto> findMonthlyDeposit(@RequestParam String txnType){
        return transactionService.findMonthlyDeposit(txnType.toUpperCase());
    }
}
