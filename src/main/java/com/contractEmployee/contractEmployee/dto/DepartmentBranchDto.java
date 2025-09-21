package com.contractEmployee.contractEmployee.dto;

import lombok.Data;

@Data
public class DepartmentBranchDto {
    private Integer id;
    private BranchDto branch;
    private DepartmentDto department;
}
