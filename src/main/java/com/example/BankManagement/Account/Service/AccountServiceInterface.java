package com.example.BankManagement.Account.Service;

import com.example.BankManagement.Account.Data.AccountDto;
import com.example.BankManagement.Account.Data.AccountTransactionCountDto;
import com.example.BankManagement.Account.Entity.Account;

import java.util.List;

public interface AccountServiceInterface {

    Account create(Account a);

    Account update(Long id, Account a);

    Account delete(Long id);

    List<AccountDto> findAll();

    AccountDto findById(Long id);

    List<AccountTransactionCountDto> accountTransactionCount(Long month);
}
