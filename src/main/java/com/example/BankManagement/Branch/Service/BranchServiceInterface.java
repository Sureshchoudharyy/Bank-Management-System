package com.example.BankManagement.Branch.Service;

import com.example.BankManagement.Branch.Data.BranchAccountDto;
import com.example.BankManagement.Branch.Data.BranchDto;
import com.example.BankManagement.Branch.Entity.Branch;

import java.util.List;

public interface BranchServiceInterface {

    Branch createBranch(Branch b);

    Branch update(Long id, Branch b);

    Branch delete(Long id);

    List<BranchDto> findAll();

    BranchDto findById(Long id);

    List<BranchAccountDto> findBranchAccount();
}
