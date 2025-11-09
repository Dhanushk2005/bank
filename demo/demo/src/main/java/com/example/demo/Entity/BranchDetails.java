package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class BranchDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long branchCode;
    private String bankName;
    private String branch;
    private String IFSCCode;

    @OneToMany(mappedBy = "branch" , cascade = CascadeType.ALL)
    @JsonIgnoreProperties("branch")
    private List<User> users;

    @ManyToOne
    @JoinColumn(name = "bankId")
    @JsonIgnoreProperties("branches")
    private Bank bank;

    public BranchDetails(){}

    public BranchDetails( String bankName, String branch, String IFSCCode, List<User> users, Bank bank) {
        this.bankName = bankName;
        this.branch = branch;
        this.IFSCCode = IFSCCode;
        this.users = users;
        this.bank = bank;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public long getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(long branchCode) {
        this.branchCode = branchCode;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getIFSCCode() {
        return IFSCCode;
    }

    public void setIFSCCode(String IFSCCode) {
        this.IFSCCode = IFSCCode;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    @Override
    public String toString() {
        return "BranchDetails{" +
                "branchCode=" + branchCode +
                ", bankName='" + bankName + '\'' +
                ", branch='" + branch + '\'' +
                ", IFSCCode='" + IFSCCode + '\'' +
                ", users=" + users +
                ", bank=" + bank +
                '}';
    }
}
