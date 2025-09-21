package com.contractEmployee.contractEmployee.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeSummaryDto {
    private Long id;
    private String staffCode;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String status;

    // Optional: branch & department summary
    private String branchName;
    private String departmentName;
}
