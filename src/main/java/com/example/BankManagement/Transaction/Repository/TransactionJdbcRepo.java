package com.example.BankManagement.Transaction.Repository;

import com.example.BankManagement.Transaction.Data.MonthlyTransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionAccountDto;
import com.example.BankManagement.Transaction.Data.TransactionDto;
import com.example.BankManagement.Transaction.Data.TransactionsTransferBtwAccountsDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransactionJdbcRepo {

    private final JdbcTemplate jdbcTemplate;

    private TransactionRowMapper rowMapper = new TransactionRowMapper();

    public TransactionJdbcRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TransactionDto> findAll(){
        String sql_query = "select * from transactions";
            return jdbcTemplate.query(sql_query, rowMapper);
    }

    public TransactionDto findById(Long id){
        String sql_query = "select * from transactions where txn_id=?";
            return jdbcTemplate.queryForObject(sql_query, rowMapper, id);
    }

    public List<TransactionAccountDto> findAvgAccountTransaction(){
        String query = """
                select a.account_type, avg(t.amount) as Average_Transaction_Amount
                from transactions t
                join accounts a on t.account_id = a.account_id
                group by a.account_type;
                """;
        return jdbcTemplate.query(query,new TransactionAccountRowMapper());
    }

    public List<TransactionsTransferBtwAccountsDto> findTransactionsTransferBtwAccounts(Long amount){
        String query = """
                select t.txn_id as Transaction_ID, t.amount as Amount, a1.account_type as Sender_Account, a2.account_type as Receiver_Account
                from transactions t
                join accounts a1 on t.account_id = a1.account_id
                join accounts a2 on t.related_account_id = a2.account_id
                where t.amount>? and (t.account_id and t.related_account_id) is not null;
                """;
        return jdbcTemplate.query(query,new TransactionsTransferBtwAccountsRowMapper(),amount);
    }

    public List<MonthlyTransactionDto> monthlyDeposit(String txnType){
        String query = """
                select monthname(t.txn_date) as Month, sum(t.amount) as Total_Deposit
                from transactions t
                where year(t.txn_date) = year(current_date()) and t.type = ?
                group by Month;
                """;
        return jdbcTemplate.query(query, new MonthlyTransactionRowMapper(),txnType);
    }
}
