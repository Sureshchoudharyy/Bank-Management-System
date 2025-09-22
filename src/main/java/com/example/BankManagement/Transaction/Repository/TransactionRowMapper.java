package com.example.BankManagement.Transaction.Repository;

import com.example.BankManagement.Transaction.Constants.Type;
import com.example.BankManagement.Transaction.Data.TransactionDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionRowMapper implements RowMapper<TransactionDto> {

    @Override
    public TransactionDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        TransactionDto t = new TransactionDto();
        t.setTxnId(rs.getLong("txn_id"));
        t.setAccountId(rs.getLong("account_id"));
        t.setAmount(rs.getDouble("amount"));
        t.setType(Type.valueOf(rs.getString("type")));
        t.setTxnDate(rs.getDate("txn_date").toLocalDate());
        t.setRelatedAccountId(rs.getLong("related_account_id"));
        return t;
    }
}
