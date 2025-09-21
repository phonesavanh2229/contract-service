package com.contractEmployee.contractEmployee.rep;

import com.contractEmployee.contractEmployee.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}