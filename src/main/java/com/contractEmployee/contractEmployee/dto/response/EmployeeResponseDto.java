package com.contractEmployee.contractEmployee.dto.response;

import com.contractEmployee.contractEmployee.dto.BranchDto;
import com.contractEmployee.contractEmployee.dto.DepartmentBranchDto;
import com.contractEmployee.contractEmployee.dto.EducationDto;
import com.contractEmployee.contractEmployee.dto.IdentityCardDto;
import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.entity.EmployeeStatus;
import com.contractEmployee.contractEmployee.entity.Gender;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class EmployeeResponseDto {
    private Integer id;
    private String staffCode;
    private String firstName;
    private String lastName;
    private Gender gender;
    private LocalDate birthday;
    private String phone;
    private String phoneTwo;       // ✅ add
    private String email;
    private EmployeeStatus status;
    private LocalDate startWorking; // ✅ add
    private String province;        // ✅ add
    private String district;        // ✅ add
    private String village;         // ✅ add


    private BranchDto branch;
    private DepartmentBranchDto departmentBranch;
    private List<IdentityCardDto> identityCards;
    private List<EducationDto> educations;
    private List<CreateContractRequest> contracts;
}
