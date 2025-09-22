package com.example.BankManagement.Loan.Service;

import com.example.BankManagement.Loan.Data.LoanDto;
import com.example.BankManagement.Loan.Entity.Loan;

import java.util.List;

public interface LoanServiceInterface {

    Loan create(Loan loan);

    Loan update(Long id, Loan loan);

    Loan delete(Long id);

    List<LoanDto> findAll();

    LoanDto findById(Long id);
}
