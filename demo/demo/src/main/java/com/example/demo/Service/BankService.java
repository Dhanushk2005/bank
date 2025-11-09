package com.example.demo.Service;


import com.example.demo.Entity.BranchDetails;
import com.example.demo.Entity.User;
import com.example.demo.Generator.NumberGenerator;
import com.example.demo.Repository.BankRepository;
import com.example.demo.Repository.BranchRepository;
import com.example.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.sql.Array;
import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class BankService {
    @Autowired
    private BankRepository bankRepository;
    @Autowired
    private BranchRepository branchRepository;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NumberGenerator numberGenerator;

    public ResponseEntity createUserAccount(
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        BigInteger PhoneNumber,
        String Email,
        String Address,
        Boolean isActive,
        String AccountType,
        long branchCode
    ){
        Long last = userRepository.findLastUser();
        if(last == null){
            last = (long)0;
        }
        BranchDetails branch = branchRepository.findByBranchCode(branchCode);
        String accountNumber = numberGenerator.numberGenerate(branch , last + 1);

        User user = new User(
                accountNumber , firstName , lastName , dateOfBirth , PhoneNumber , Email ,
                Address , isActive , AccountType , branch , new ArrayList<>()
        );

        UserRepository.save(user);
    }
}
