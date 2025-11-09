package com.example.demo.Generator;

import com.example.demo.Entity.Bank;
import com.example.demo.Entity.BranchDetails;
import com.example.demo.Entity.User;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class NumberGenerator {

    public String numberGenerate(BranchDetails branch , long userId){
        StringBuilder sb = new StringBuilder();
        Bank bank = branch.getBank();
        sb.append(bank.getBankId());
        sb.append(branch.getBranchCode());
        String format = String.format("%06d",userId);
        sb.append(format);
        return sb.toString();
    }

    public String IFSCGenerator(Bank bank , long branchCode){
        String ifsc = bank.getBankCode() + branchCode;
        return ifsc;
    }

    public int CVVGenerator(int num){
        int cvv = 0;
        Random rand = new Random();
        for (int i = 0 ;i < num ; i++){
            int n = rand.nextInt();
            cvv = (cvv * 10) + n;
        }
        return cvv;
    }

}
