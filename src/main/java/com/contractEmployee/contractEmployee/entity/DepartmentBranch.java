package com.contractEmployee.contractEmployee.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "department_branch")
@Data
@NoArgsConstructor
public class DepartmentBranch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;   // ✅ correct: FK → department.id

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;           // ✅ correct: FK → branch.id
}
