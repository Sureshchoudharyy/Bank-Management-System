package com.example.BankManagement.Account.Repository;

import com.example.BankManagement.Account.Data.AccountDto;
import com.example.BankManagement.Account.Data.AccountTransactionCountDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountJdbcRepo {

    private final JdbcTemplate jdbcTemplate;

    private AccountRowMapper rowMapper = new AccountRowMapper();

    public AccountJdbcRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<AccountDto> findAll(){
        String sql_query = "select * from accounts";
            return jdbcTemplate.query(sql_query, rowMapper);
    }

    public AccountDto findById(Long id){
        String sql_query = "select * from accounts where account_id=?";
            return jdbcTemplate.queryForObject(sql_query, rowMapper, id);
    }

    public List<AccountTransactionCountDto> accountTransactionCount(Long month){
        String query = """
                    select a.account_id, a.opened_date, count(txn_id) as Transaction_count
                    from accounts a
                    left join transactions t on a.account_id = t.account_id
                    where opened_date>=current_date()-interval ? month 
                    group by a.account_id, a.opened_date;
                """;
        return jdbcTemplate.query(query, new AccountTransactionCountRowMapper(),month);
    }
}
