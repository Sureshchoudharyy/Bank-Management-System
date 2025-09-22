package com.example.BankManagement.Customer.Repository;

import com.example.BankManagement.Customer.Data.CustomerLoanTransactionDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerLoanTransactionRowMapper implements RowMapper<CustomerLoanTransactionDto> {
    @Override
    public CustomerLoanTransactionDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        CustomerLoanTransactionDto c = new CustomerLoanTransactionDto();
        c.setCustomerName(rs.getString("Customer_Name"));
        c.setLoanAmount(rs.getDouble("Loan_Amount"));
        c.setLastTransactionDate(rs.getDate("Last_Transaction_Date").toLocalDate());
        return c;
    }
}
