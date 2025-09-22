package com.example.BankManagement.Loan.Repository;

import com.example.BankManagement.Loan.Constants.Status;
import com.example.BankManagement.Loan.Data.LoanDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LoanRowMapper implements RowMapper<LoanDto> {

    @Override
    public LoanDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        LoanDto loan = new LoanDto();
        loan.setLoanId(rs.getLong("loan_id"));
        loan.setCustomerId(rs.getLong("customer_id"));
        loan.setBranchId(rs.getLong("branch_id"));
        loan.setAmount(rs.getDouble("amount"));
        loan.setInterestRate(rs.getDouble("interest_rate"));
        loan.setStartDate(rs.getDate("start_date").toLocalDate());
        loan.setEndDate(rs.getDate("end_date").toLocalDate());
        loan.setStatus(Status.valueOf(rs.getString("status")));
        return loan;
    }
}
