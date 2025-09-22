package com.example.BankManagement.Customer.Service;

import com.example.BankManagement.Customer.Data.*;
import com.example.BankManagement.Customer.Entity.Customer;

import java.util.List;

public interface CustomerServiceInterface {

    Customer createCustomer(Customer c);

    Customer update(Long id, Customer c);

    Customer delete(Long id);

    List<CustomerDto> findAll();

    CustomerDto findById(Long id);

    List<CustomerAccountDto> findCustomerAccounts();

    List<CustomerBalanceDto> findCustomersTotalBalanceGreaterThan(Double balance);

    List<CustomerLoanFdBalanceDto> findCustomerLoanFdBalance(String status, String accountType);

    List<CustomerLoanTransactionDto> findCustomerLoanWithLastTxnDate(String status, Long year);
}
