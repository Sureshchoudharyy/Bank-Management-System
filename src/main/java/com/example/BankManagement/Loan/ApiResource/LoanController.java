package com.example.BankManagement.Loan.ApiResource;

import com.example.BankManagement.Loan.Data.LoanDto;
import com.example.BankManagement.Loan.Entity.Loan;
import com.example.BankManagement.Loan.Service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping
    public Loan create(@RequestBody Loan l){
        return loanService.create(l);
    }

    @PutMapping("/{id}")
    public Loan update(@PathVariable Long id, @RequestBody Loan loan){
        return loanService.update(id,loan);
    }

    @DeleteMapping("/{id}")
    public Loan delete(@PathVariable Long id){
        return loanService.delete(id);
    }

    @GetMapping
    public List<LoanDto> getAllCustomer(){
        return loanService.findAll();
    }

    @GetMapping("/{id}")
    public LoanDto getCustomerById(@PathVariable Long id){
        return loanService.findById(id);
    }
}
