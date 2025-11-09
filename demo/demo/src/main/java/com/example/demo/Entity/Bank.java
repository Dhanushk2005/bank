package com.example.demo.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Bank {

    @Id
    private long bankId;
    private String bankName;
    private String bankCode;
    private String managerName;


    @OneToMany(mappedBy = "bank" , cascade = CascadeType.ALL)
    @JsonIgnoreProperties("bank")
    private List<BranchDetails> branches;

    public Bank(){}

    public Bank(long bankId, String bankName, String bankCode, String managerName, List<BranchDetails> branches) {
        this.bankId = bankId;
        this.bankName = bankName;
        this.bankCode = bankCode;
        this.managerName = managerName;
        this.branches = branches;
    }

    public long getBankId() {
        return bankId;
    }

    public void setBankId(long bankId) {
        this.bankId = bankId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public List<BranchDetails> getBranches() {
        return branches;
    }

    public void setBranches(List<BranchDetails> branches) {
        this.branches = branches;
    }


    @Override
    public String toString() {
        return "Bank{" +
                "bankId=" + bankId +
                ", bankName='" + bankName + '\'' +
                ", bankCode='" + bankCode + '\'' +
                ", managerName='" + managerName + '\'' +
                ", branches=" + branches +
                '}';
    }
}
