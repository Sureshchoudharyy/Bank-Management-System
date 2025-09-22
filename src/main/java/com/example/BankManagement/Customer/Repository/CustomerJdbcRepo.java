package com.example.BankManagement.Customer.Repository;

import com.example.BankManagement.Customer.Data.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerJdbcRepo {

    private final JdbcTemplate jdbcTemplate;

    private CustomerRowMapper rowMapper = new CustomerRowMapper();

    public CustomerJdbcRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CustomerDto> findAll(){
        String sql_query = "select * from customers";
            return jdbcTemplate.query(sql_query, rowMapper);
    }

    public CustomerDto findById(Long id){
        String sql_query = "select * from customers where customer_id=?";
            return jdbcTemplate.queryForObject(sql_query, rowMapper, id);
    }

    public List<CustomerAccountDto> findCustomerAccounts() {
        String sql = """
            select concat(IFNULL(c.first_name,''), ' ', IFNULL(c.last_name,'')) as Customer_Name,
                   a.account_type,
                   a.balance
            from customers as c
            join accounts as a on c.customer_id = a.customer_id
            """;

        return jdbcTemplate.query(sql, new CustomerAccountRowMapper());
    }

    public List<CustomerBalanceDto> findCustomersTotalBalanceGreaterThan(Double balance){
        String query = """
                select c.customer_id, concat(IFNULL(c.first_name,''), ' ', IFNULL(c.last_name,'')) as Customer_name, sum(a.balance) as Total_Balance
                from customers c
                join accounts a on c.customer_id = a.customer_id
                group by c.customer_id, customer_name
                having Total_Balance>?;
                """;
        return jdbcTemplate.query(query,new CustomerBalanceRowMapper(),balance);
    }

    public List<CustomerLoanFdBalanceDto> findCustomerLoanFdBalance(String status, String accountType){
        String query = """
                select concat(IFNULL(c.first_name,''), ' ', IFNULL(c.last_name,'')) as Customer_Name, l.amount as loan_amount, a.balance as Fixed_Deposit_balance
                from customers c
                join loans l on c.customer_id = l.customer_id
                join accounts a on c.customer_id = a.customer_id
                where l.status = ? and a.account_type = ?;
                """;
        return jdbcTemplate.query(query,new CustomerLoanFdBalanceRowMapper(),status,accountType);
    }

    public List<CustomerLoanTransactionDto> findCustomerLoanWithLastTxnDate(String status, Long year){
        String query = """
                select concat(IFNULL(c.first_name,''), ' ', IFNULL(last_name,'')) as Customer_Name, l.amount as Loan_Amount, max(t.txn_date) as Last_Transaction_Date
                from customers c
                left join accounts a on c.customer_id = a.customer_id
                join transactions t on a.account_id = t.account_id
                join loans l on c.customer_id = l.customer_id
                where l.status = ?
                group by Customer_name, Loan_Amount
                Having year(Last_Transaction_Date) not in (?);
                """;
        return jdbcTemplate.query(query,new CustomerLoanTransactionRowMapper(),status,year);
    }
}
