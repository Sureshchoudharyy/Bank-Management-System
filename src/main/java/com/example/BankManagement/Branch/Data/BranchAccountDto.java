package com.example.BankManagement.Branch.Data;

public class BranchAccountDto {
    private String branchName;
    private String city;
    private Long totalAccounts;

    public BranchAccountDto() {
    }

    public BranchAccountDto(String branchName, String city, Long totalAccounts) {
        this.branchName = branchName;
        this.city = city;
        this.totalAccounts = totalAccounts;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Long getTotalAccounts() {
        return totalAccounts;
    }

    public void setTotalAccounts(Long totalAccounts) {
        this.totalAccounts = totalAccounts;
    }
}
