package com.contractEmployee.contractEmployee.rep;

import com.contractEmployee.contractEmployee.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BranchRepository extends JpaRepository<Branch, Long> {
    Branch findById(Branch id);

}