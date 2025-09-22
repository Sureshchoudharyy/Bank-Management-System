package com.example.BankManagement.Branch.Repository;

import com.example.BankManagement.Branch.Data.BranchAccountDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;


public class BranchAccountRowMapper implements RowMapper<BranchAccountDto> {

    @Override
    public BranchAccountDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        BranchAccountDto b = new BranchAccountDto();
        b.setBranchName(rs.getString("branch_name"));
        b.setCity(rs.getString("city"));
        b.setTotalAccounts(rs.getLong("Total_Accounts"));
        return b;
    }
}
