package com.example.BankManagement.Account.ApiResource;

import com.example.BankManagement.Account.Data.AccountDto;
import com.example.BankManagement.Account.Data.AccountTransactionCountDto;
import com.example.BankManagement.Account.Entity.Account;
import com.example.BankManagement.Account.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public Account create(@RequestBody Account a){
        return accountService.create(a);
    }

    @PutMapping("/{id}")
    public Account update(@PathVariable Long id, @RequestBody Account a){
        return accountService.update(id,a);
    }

    @DeleteMapping("/{id}")
    public Account delete(@PathVariable Long id){
        return accountService.delete(id);
    }

    @GetMapping
    public List<AccountDto> getAllCustomer(){
        return accountService.findAll();
    }

    @GetMapping("/{id}")
    public AccountDto getCustomerById(@PathVariable Long id){
        return accountService.findById(id);
    }

    @GetMapping("/account-transaction-count")
    public List<AccountTransactionCountDto> accountTransactionCount(@RequestParam Long month){
        return accountService.accountTransactionCount(month);
    }
}
