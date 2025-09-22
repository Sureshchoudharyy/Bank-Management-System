package com.example.BankManagement.Account.Repository;

import com.example.BankManagement.Account.Data.AccountTransactionCountDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountTransactionCountRowMapper implements RowMapper<AccountTransactionCountDto> {
    @Override
    public AccountTransactionCountDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        AccountTransactionCountDto a = new AccountTransactionCountDto();
        a.setAccountId(rs.getLong("account_id"));
        a.setOpenedDate(rs.getDate("opened_date").toLocalDate());
        a.setTransactionCount(rs.getLong("Transaction_count"));
        return a;
    }
}
