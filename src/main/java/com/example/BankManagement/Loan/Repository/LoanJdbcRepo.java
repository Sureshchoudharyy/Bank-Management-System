package com.example.BankManagement.Loan.Repository;

import com.example.BankManagement.Loan.Data.LoanDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LoanJdbcRepo {

    private final JdbcTemplate jdbcTemplate;

    private LoanRowMapper rowMapper = new LoanRowMapper();

    public LoanJdbcRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<LoanDto> findAll(){
        String sql_query = "select * from loans";
            return jdbcTemplate.query(sql_query, rowMapper);
    }

    public LoanDto findById(Long id){
        String sql_query = "select * from loans where loan_id=?";
            return jdbcTemplate.queryForObject(sql_query, rowMapper, id);
    }
}
