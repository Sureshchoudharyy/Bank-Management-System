package com.example.BankManagement.Transaction.Repository;

import com.example.BankManagement.Account.Constants.AccountType;
import com.example.BankManagement.Transaction.Data.TransactionsTransferBtwAccountsDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionsTransferBtwAccountsRowMapper implements RowMapper<TransactionsTransferBtwAccountsDto> {
    @Override
    public TransactionsTransferBtwAccountsDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        TransactionsTransferBtwAccountsDto t = new TransactionsTransferBtwAccountsDto();
        t.setTransactionId(rs.getLong("Transaction_ID"));
        t.setAmount(rs.getDouble("Amount"));
        t.setSenderAccount(AccountType.valueOf(rs.getString("Sender_Account")));
        t.setReceiverAccount(AccountType.valueOf(rs.getString("Receiver_Account")));
        return t;
    }
}
