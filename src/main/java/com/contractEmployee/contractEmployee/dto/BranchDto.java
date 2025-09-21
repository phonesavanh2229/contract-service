package com.contractEmployee.contractEmployee.dto;

import lombok.Data;

@Data
public class BranchDto {
    private Long id;
    private String name;
    private boolean mainBranch;
    private Long districtId;
}
