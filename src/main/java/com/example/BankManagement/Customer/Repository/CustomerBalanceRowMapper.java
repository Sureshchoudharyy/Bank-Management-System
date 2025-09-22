package com.example.BankManagement.Customer.Repository;

import com.example.BankManagement.Customer.Data.CustomerBalanceDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerBalanceRowMapper implements RowMapper<CustomerBalanceDto> {

    @Override
    public CustomerBalanceDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        CustomerBalanceDto cb = new CustomerBalanceDto();
        cb.setCustomerId(rs.getLong("customer_id"));
        cb.setCustomerName(rs.getString("Customer_name"));
        cb.setTotalBalance(rs.getDouble("Total_Balance"));
        return cb;
    }
}
