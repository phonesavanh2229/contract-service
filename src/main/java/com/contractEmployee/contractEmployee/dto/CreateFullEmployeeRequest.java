package com.contractEmployee.contractEmployee.dto;

import com.contractEmployee.contractEmployee.entity.EmployeeStatus;
import com.contractEmployee.contractEmployee.entity.Gender;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CreateFullEmployeeRequest {
    private String staffCode;
    private String firstName;
    private String lastName;
    private Gender gender;
    private LocalDate birthday;
    private String phone;
    private String phoneTwo;
    private String email;
    private LocalDate startWorking;
    private EmployeeStatus status;
    private String province;
    private String district;
    private String village;

    private Long branchId;
    private Long departmentBranchId;

    private List<IdentityCardDto> identityCards;
    private List<EducationDto> educations;
}
