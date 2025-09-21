package com.contractEmployee.contractEmployee.services;

import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.dto.response.ContractResponseDto;

import java.util.List;

public interface ContractService {

    ContractResponseDto createContract(Long employeeId, CreateContractRequest request);

    ContractResponseDto renewContract(Long employeeId, CreateContractRequest request);

    List<ContractResponseDto> getContractsByEmployee(Long employeeId);
}
