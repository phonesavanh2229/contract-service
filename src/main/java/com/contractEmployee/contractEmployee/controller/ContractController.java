package com.contractEmployee.contractEmployee.controller;

import com.contractEmployee.contractEmployee.dto.response.ApiResponse;
import com.contractEmployee.contractEmployee.dto.response.ContractResponseDto;
import com.contractEmployee.contractEmployee.services.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    // ✅ Create new contract
    @PostMapping("/{employeeId}")
    public ResponseEntity<ApiResponse<ContractResponseDto>> createContract(
            @PathVariable Long employeeId,
            @RequestBody CreateContractRequest request
    ) {
        ContractResponseDto saved = contractService.createContract(employeeId, request);
        return ResponseEntity.ok(ApiResponse.success("Contract created successfully", saved));
    }

    // ✅ Renew contract
    @PostMapping("/renew/{employeeId}")
    public ResponseEntity<ApiResponse<ContractResponseDto>> renewContract(
            @PathVariable Long employeeId,
            @RequestBody CreateContractRequest request
    ) {
        ContractResponseDto renewed = contractService.renewContract(employeeId, request);
        return ResponseEntity.ok(ApiResponse.success("Contract renewed successfully", renewed));
    }

    // ✅ Get contracts by employee
    @GetMapping("/{employeeId}")
    public ResponseEntity<ApiResponse<List<ContractResponseDto>>> getContractsByEmployee(
            @PathVariable Long employeeId
    ) {
        List<ContractResponseDto> contracts = contractService.getContractsByEmployee(employeeId);
        return ResponseEntity.ok(ApiResponse.success("Contracts fetched successfully", contracts));
    }
}
