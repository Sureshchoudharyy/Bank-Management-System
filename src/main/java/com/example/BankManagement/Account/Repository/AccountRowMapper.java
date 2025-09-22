package com.example.BankManagement.Account.Repository;

import com.example.BankManagement.Account.Constants.AccountType;
import com.example.BankManagement.Account.Data.AccountDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRowMapper implements RowMapper<AccountDto> {

    @Override
    public AccountDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        AccountDto a = new AccountDto();
        a.setAccountId(rs.getLong("account_id"));
        a.setCustomerId(rs.getLong("customer_id"));
        a.setBranchId(rs.getLong("branch_id"));
        a.setAccountType(AccountType.valueOf(rs.getString("account_type")));
        a.setBalance(rs.getDouble("balance"));
        a.setOpenedDate(rs.getDate("opened_date").toLocalDate());
        return a;
    }
}
