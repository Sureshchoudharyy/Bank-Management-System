package com.example.BankManagement.Branch.ApiResource;

import com.example.BankManagement.Branch.Data.BranchAccountDto;
import com.example.BankManagement.Branch.Data.BranchDto;
import com.example.BankManagement.Branch.Entity.Branch;
import com.example.BankManagement.Branch.Service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    @Autowired
    private BranchService branchService;

    @PostMapping
    public Branch createBranch(@RequestBody Branch b){
        return branchService.createBranch(b);
    }

    @PutMapping("/{id}")
    public Branch update(@PathVariable Long id, @RequestBody Branch b){
        return branchService.update(id,b);
    }

    @DeleteMapping("/{id}")
    public Branch delete(@PathVariable Long id){
        return branchService.delete(id);
    }

    @GetMapping
    public List<BranchDto> getAllCustomer(){
        return branchService.findAll();
    }

    @GetMapping("/{id}")
    public BranchDto getCustomerById(@PathVariable Long id){
        return branchService.findById(id);
    }

    @GetMapping("/branch-accounts")
    public List<BranchAccountDto> findBranchAccount(){
        return branchService.findBranchAccount();
    }
}
