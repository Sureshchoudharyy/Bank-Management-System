package com.example.BankManagement.Loan.Service;

import com.example.BankManagement.Exception.DataNotFoundException;
import com.example.BankManagement.Exception.IdNotFoundException;
import com.example.BankManagement.Loan.Data.LoanDto;
import com.example.BankManagement.Loan.Entity.Loan;
import com.example.BankManagement.Loan.Repository.LoanJdbcRepo;
import com.example.BankManagement.Loan.Repository.LoanJpaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LoanService implements LoanServiceInterface{
    @Autowired
    private LoanJpaRepo jpaRepo;
    @Autowired
    private LoanJdbcRepo jdbcRepo;

    public Loan create(Loan t){
        return jpaRepo.save(t);
    }

    public Loan update(Long id, Loan l){
        Loan loan = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Loan with ID "+id+" not found"));
        loan.setAmount(l.getAmount());
        loan.setInterestRate(l.getInterestRate());
        loan.setStartDate(l.getStartDate());
        loan.setEndDate(l.getEndDate());
        loan.setStatus(l.getStatus());
        jpaRepo.save(loan);
        return loan;
    }

    public Loan delete(Long id){
        Loan loan = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Loan with ID "+id+" not found"));
        jpaRepo.delete(loan);
        return loan;
    }

    public List<LoanDto> findAll(){
        List<LoanDto> loans = jdbcRepo.findAll();
        if(loans==null||loans.isEmpty()){
            throw new DataNotFoundException("No loans found");
        }
        return loans;
    }

    public LoanDto findById(Long id){
        if(id==null){
            throw new IdNotFoundException("ID cannot be null");
        }
        LoanDto l = jdbcRepo.findById(id);

        if(l==null){
            throw new IdNotFoundException("Loan with Id "+id+" not found");
        }

        return l;
    }
}
