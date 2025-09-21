package com.contractEmployee.contractEmployee.dto.request;

import com.contractEmployee.contractEmployee.dto.ContractFileDto;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data

public class CreateContractRequest {
    private Long id;
    private String contractNumber;
    private String contractType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    private Long employeeId;          // FK → employee
    private Long previousContractId;  // FK → previous contract

    private List<ContractFileDto> contractFiles;
}
