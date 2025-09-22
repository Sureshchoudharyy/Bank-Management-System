package com.example.BankManagement.Customer.Service;

import com.example.BankManagement.Customer.Data.*;
import com.example.BankManagement.Customer.Entity.Customer;
import com.example.BankManagement.Customer.Repository.CustomerJdbcRepo;
import com.example.BankManagement.Customer.Repository.CustomerJpaRepo;
import com.example.BankManagement.Exception.DataNotFoundException;
import com.example.BankManagement.Exception.IdNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CustomerService implements CustomerServiceInterface{
    @Autowired
    private CustomerJpaRepo jpaRepo;
    @Autowired
    private CustomerJdbcRepo jdbcRepo;

    public Customer createCustomer(Customer c){
        return jpaRepo.save(c);
    }

    public Customer update(Long id,Customer c){
        Customer customer = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Customer with ID "+id+" not found"));
        customer.setFirstName(c.getFirstName());
        customer.setLastName(c.getLastName());
        customer.setEmail(c.getEmail());
        customer.setPhone(c.getPhone());
        customer.setJoinDate(c.getJoinDate());
        jpaRepo.save(customer);
        return customer;
    }

    public Customer delete(Long id){
        Customer customer = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Customer with ID "+id+" not found"));
        jpaRepo.delete(customer);
        return customer;
    }

    public List<CustomerDto> findAll(){
        List<CustomerDto> customers = jdbcRepo.findAll();
        if(customers==null||customers.isEmpty()){
            throw new DataNotFoundException("No customers found");
        }
        return customers;
    }

    public CustomerDto findById(Long id){
        if(id==null){
            throw new IdNotFoundException("ID cannot be null");
        }
        CustomerDto c = jdbcRepo.findById(id);

        if(c==null){
            throw new IdNotFoundException("Customer with ID : "+id+" not found");
        }
        return c;
    }

    public List<CustomerAccountDto> findCustomerAccounts(){
        List<CustomerAccountDto> customerAccounts = jdbcRepo.findCustomerAccounts();
        if(customerAccounts==null||customerAccounts.isEmpty()){
            throw new DataNotFoundException("Customers with their account type and balance is not found");
        }
        return customerAccounts;
    }

    public List<CustomerBalanceDto> findCustomersTotalBalanceGreaterThan(Double balance){
        if(balance==null){
            throw new DataNotFoundException("Balance cannot be null");
        }

        List<CustomerBalanceDto> customerBalance = jdbcRepo.findCustomersTotalBalanceGreaterThan(balance);

        if(customerBalance==null||customerBalance.isEmpty()){
            throw new DataNotFoundException("Cannot found the customers total balance greater than "+balance);
        }
        return customerBalance;
    }

    public List<CustomerLoanFdBalanceDto> findCustomerLoanFdBalance(String status, String accountType){
        if(status==null && accountType==null){
            throw new DataNotFoundException("Status and account type cannot be null");
        }

        List<CustomerLoanFdBalanceDto> customerLoanFdBalance = jdbcRepo.findCustomerLoanFdBalance(status,accountType);

        if(customerLoanFdBalance==null||customerLoanFdBalance.isEmpty()){
            throw new DataNotFoundException("Cannot found customers who have both loan and FD account");
        }
        return customerLoanFdBalance;
    }

    public List<CustomerLoanTransactionDto> findCustomerLoanWithLastTxnDate(String status, Long year){
        if(status==null && year==null){
            throw new DataNotFoundException("Status and Year cannot be null");
        }

        List<CustomerLoanTransactionDto> customerLoanTransaction = jdbcRepo.findCustomerLoanWithLastTxnDate(status,year);

        if(customerLoanTransaction==null|| customerLoanTransaction.isEmpty()){
            throw new DataNotFoundException("Cannot found customers who haven't performed any transactions in "+year+" but have "+status+" loans.");
        }
        return customerLoanTransaction;
    }

    public List<Customer> findByLastName(String lastName){
        return jpaRepo.findByLastName(lastName);
    }
}
