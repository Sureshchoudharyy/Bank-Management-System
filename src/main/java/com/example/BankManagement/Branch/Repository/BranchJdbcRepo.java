package com.example.BankManagement.Branch.Repository;

import com.example.BankManagement.Branch.Data.BranchAccountDto;
import com.example.BankManagement.Branch.Data.BranchDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BranchJdbcRepo {

    private final JdbcTemplate jdbcTemplate;

    private BranchRowMapper rowMapper = new BranchRowMapper();

    public BranchJdbcRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<BranchDto> findAll(){
        String sql_query = "select * from branches";
            return jdbcTemplate.query(sql_query, rowMapper);
    }

    public BranchDto findById(Long id){
        String sql_query = "select * from branches where branch_id=?";
            return jdbcTemplate.queryForObject(sql_query, rowMapper, id);
    }

    public List<BranchAccountDto> findBranchAccounts(){
        String query = """
                select b.branch_name, b.city, count(a.account_id) as Total_Accounts
                from branches b
                left join accounts a on b.branch_id = a.branch_id
                group by b.branch_name, b.city;
                """;
        return jdbcTemplate.query(query,new BranchAccountRowMapper());
    }
}
