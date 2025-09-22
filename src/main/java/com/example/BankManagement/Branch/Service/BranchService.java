package com.example.BankManagement.Branch.Service;

import com.example.BankManagement.Branch.Data.BranchAccountDto;
import com.example.BankManagement.Branch.Data.BranchDto;
import com.example.BankManagement.Branch.Entity.Branch;
import com.example.BankManagement.Branch.Repository.BranchJdbcRepo;
import com.example.BankManagement.Branch.Repository.BranchJpaRepo;
import com.example.BankManagement.Exception.DataNotFoundException;
import com.example.BankManagement.Exception.IdNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BranchService implements BranchServiceInterface{
    @Autowired
    private BranchJpaRepo jpaRepo;
    @Autowired
    private BranchJdbcRepo jdbcRepo;

    public Branch createBranch(Branch b){
        return jpaRepo.save(b);
    }

    public Branch update(Long id,Branch b){
        Branch branch = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Branch with Id "+id+" not found"));
        branch.setBranchName(b.getBranchName());
        branch.setCity(b.getCity());
        jpaRepo.save(branch);
        return branch;
    }

    public Branch delete(Long id){
        Branch branch = jpaRepo.findById(id)
                .orElseThrow(()->new IdNotFoundException("Branch with Id "+id+" not found"));
        jpaRepo.delete(branch);
        return branch;
    }

    public List<BranchDto> findAll(){
        List<BranchDto> branches = jdbcRepo.findAll();

        if(branches == null || branches.isEmpty()){
            throw new DataNotFoundException("No Branches Found");
        }
        return branches;
    }

    public BranchDto findById(Long id){
        if(id==null){
            throw new IdNotFoundException("ID cannot be null");
        }

        BranchDto b = jdbcRepo.findById(id);

        if(b==null){
            throw new IdNotFoundException("Branch with ID : "+id+" not found");
        }
        return b;
    }

    public List<BranchAccountDto> findBranchAccount(){
        List<BranchAccountDto> branchAccounts = jdbcRepo.findBranchAccounts();

        if(branchAccounts == null || branchAccounts.isEmpty()){
            throw new DataNotFoundException("No accounts found with any branch");
        }
        return branchAccounts;
    }
}
