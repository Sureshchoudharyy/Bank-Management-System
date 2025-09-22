package com.example.BankManagement.Transaction.Repository;

import com.example.BankManagement.Account.Constants.AccountType;
import com.example.BankManagement.Transaction.Constants.Type;
import com.example.BankManagement.Transaction.Data.TransactionAccountDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionAccountRowMapper implements RowMapper<TransactionAccountDto> {
    @Override
    public TransactionAccountDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        TransactionAccountDto ta = new TransactionAccountDto();
        ta.setAccountType(AccountType.valueOf(rs.getString("account_type")));
        Double balance = rs.getDouble("Average_Transaction_Amount");
        String formattedBalance = String.format("%.2f", balance);
        ta.setAvgTransactionAmount(Double.valueOf(formattedBalance));
        return ta;
    }
}
