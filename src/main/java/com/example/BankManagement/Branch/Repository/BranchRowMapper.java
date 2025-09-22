package com.example.BankManagement.Branch.Repository;


import com.example.BankManagement.Branch.Data.BranchDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BranchRowMapper implements RowMapper<BranchDto> {

    @Override
    public BranchDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        BranchDto b = new BranchDto();
        b.setBranchId(rs.getLong("branch_id"));
        b.setBranchName(rs.getString("branch_name"));
        b.setCity(rs.getString("city"));
        return b;
    }
}
