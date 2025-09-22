package com.example.BankManagement.Customer.Repository;

import com.example.BankManagement.Customer.Data.CustomerAccountDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;


public class CustomerAccountRowMapper implements RowMapper<CustomerAccountDto> {

    @Override
    public CustomerAccountDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        CustomerAccountDto c = new CustomerAccountDto();
        c.setCustomerName(rs.getString("Customer_Name"));
        c.setAccountType(rs.getString("account_type"));
        c.setBalance(rs.getDouble("balance"));
        return c;
    }
}
