package com.contractEmployee.contractEmployee.dto;

import com.contractEmployee.contractEmployee.dto.request.EmployeeRequest;
import lombok.Data;

import java.util.List;
@Data
public class CompositeEmployeeRequest {
    private EmployeeRequest employee;
    private ContractRequest contract;
    private List<EducationRequest> educations;
    private List<ContractFileDto> contractFiles;
    private IdentityCardDto identityCard;
}
