package com.example.BankManagement.Customer.ApiResource;

import com.example.BankManagement.Customer.Data.*;
import com.example.BankManagement.Customer.Entity.Customer;
import com.example.BankManagement.Customer.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody Customer c){
        return customerService.createCustomer(c);
    }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer c){
        return customerService.update(id,c);
    }

    @DeleteMapping("/{id}")
    public Customer delete(@PathVariable Long id){
        return customerService.delete(id);
    }

    @GetMapping
    public List<CustomerDto> getAllCustomer(){
        return customerService.findAll();
    }

    @GetMapping("/{id}")
    public CustomerDto getCustomerById(@PathVariable Long id){
        return customerService.findById(id);
    }

    @GetMapping("/customer-accounts")
    public List<CustomerAccountDto> findCustomerAccounts(){
        return customerService.findCustomerAccounts();
    }

    @GetMapping("/customer-balance")
    public List<CustomerBalanceDto> findCustomersTotalBalanceGreaterThan(@RequestParam Double balance){
        return customerService.findCustomersTotalBalanceGreaterThan(balance);
    }

    @GetMapping("/customer-loan-fd-bal")
    public List<CustomerLoanFdBalanceDto> findCustomerLoanFdBalance(@RequestParam String status, @RequestParam String accountType){
        status = status.toUpperCase();
        accountType = accountType.toUpperCase();
        return customerService.findCustomerLoanFdBalance(status,accountType);
    }

    @GetMapping("/customer-loan-date")
    public List<CustomerLoanTransactionDto> findCustomerLoanWithLastTxnDate(@RequestParam String status, @RequestParam Long year){
        return customerService.findCustomerLoanWithLastTxnDate(status.toUpperCase(),year);
    }

    @GetMapping("/find")
    public List<Customer> findByLastName(@RequestParam String lastName){
        return customerService.findByLastName(lastName);
    }
}
