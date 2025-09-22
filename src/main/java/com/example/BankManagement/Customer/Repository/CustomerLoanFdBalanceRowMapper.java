package com.example.BankManagement.Customer.Repository;

import com.example.BankManagement.Customer.Data.CustomerLoanFdBalanceDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerLoanFdBalanceRowMapper implements RowMapper<CustomerLoanFdBalanceDto> {
    @Override
    public CustomerLoanFdBalanceDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        CustomerLoanFdBalanceDto clf = new CustomerLoanFdBalanceDto();
        clf.setCustomerName(rs.getString("Customer_Name"));
        clf.setLoanAmount(rs.getDouble("loan_amount"));
        clf.setFdBalance(rs.getDouble("Fixed_Deposit_balance"));
        return clf;
    }
}
