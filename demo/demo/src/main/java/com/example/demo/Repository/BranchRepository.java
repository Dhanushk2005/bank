package com.example.demo.Repository;


import com.example.demo.Entity.BranchDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchRepository extends JpaRepository<BranchDetails , Long> {

    public BranchDetails findByBranchCode(long branchCode);
}
