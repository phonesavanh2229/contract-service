package com.contractEmployee.contractEmployee.dto.request;
import com.contractEmployee.contractEmployee.entity.EmployeeStatus;
import com.contractEmployee.contractEmployee.entity.Gender;
import lombok.Data;


import java.time.LocalDate;
@Data
public class EmployeeRequest {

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

}
