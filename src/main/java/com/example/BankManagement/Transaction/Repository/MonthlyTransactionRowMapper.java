package com.example.BankManagement.Transaction.Repository;

import com.example.BankManagement.Transaction.Data.MonthlyTransactionDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MonthlyTransactionRowMapper implements RowMapper<MonthlyTransactionDto> {
    @Override
    public MonthlyTransactionDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        MonthlyTransactionDto m = new MonthlyTransactionDto();
        m.setMonth(rs.getString("Month"));
        m.setTotalDeposit(rs.getDouble("Total_Deposit"));
        return m;
    }
}
