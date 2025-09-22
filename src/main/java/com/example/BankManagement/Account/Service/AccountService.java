package com.example.BankManagement.Account.Service;

import com.example.BankManagement.Account.Data.AccountDto;
import com.example.BankManagement.Account.Data.AccountTransactionCountDto;
import com.example.BankManagement.Account.Entity.Account;
import com.example.BankManagement.Account.Repository.AccountJdbcRepo;
import com.example.BankManagement.Account.Repository.AccountJpaRepo;
import com.example.BankManagement.Exception.DataNotFoundException;
import com.example.BankManagement.Exception.IdNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AccountService implements AccountServiceInterface{
    @Autowired
    private AccountJpaRepo jpaRepo;
    @Autowired
    private AccountJdbcRepo jdbcRepo;

    public Account create(Account a){
        return jpaRepo.save(a);
    }

    public Account update(Long id,Account a){
        Account account = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Account with Id "+id+" not found"));
        account.setAccountType(a.getAccountType());
        account.setBalance(a.getBalance());
        account.setOpenedDate(a.getOpenedDate());
        jpaRepo.save(account);
        return account;
    }

    public Account delete(Long id){
        Account account = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Account with ID "+id+" not found"));
        jpaRepo.delete(account);
        return account;
    }

    public List<AccountDto> findAll(){
        List<AccountDto> accounts =  jdbcRepo.findAll();

        if(accounts == null || accounts.isEmpty()){
            throw new DataNotFoundException("No Accounts Found");
        }

        return accounts;
    }

    public AccountDto findById(Long id){
        if(id==null){
            throw new IdNotFoundException("ID cannot be null");
        }
        AccountDto a = jdbcRepo.findById(id);

        if(a==null){
            throw new IdNotFoundException("Customer with ID : "+id+" not found");
        }
        return a;
    }

    public List<AccountTransactionCountDto> accountTransactionCount(Long month){
        if(month==null){
            throw new DataNotFoundException("Month cannot be null");
        }

        List<AccountTransactionCountDto> counts = jdbcRepo.accountTransactionCount(month);

        if (counts == null || counts.isEmpty()) {
            throw new DataNotFoundException("No transaction counts found for last " + month+" months");
        }
        return counts;
    }
}
