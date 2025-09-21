package com.contractEmployee.contractEmployee.dto;

import com.contractEmployee.contractEmployee.entity.EmployeeStatus;
import com.contractEmployee.contractEmployee.entity.Gender;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeDto {
    private Long id;
    private String staffCode;
    private String firstName;
    private String lastName;
    private Gender gender;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    private String province;
    private String district;
    private String village;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate startWorking;

    private String email;
    private String phone;

    private EmployeeStatus status;

    // 🔗 add foreign key references for response
    private Long branchId;
    private Long departmentBranchId;
}
