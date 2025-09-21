package com.contractEmployee.contractEmployee.controller;

import com.contractEmployee.contractEmployee.dto.response.ApiResponse;
import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.services.ContractSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractSummaryController {

    private final ContractSummaryService contractSummaryService;

    // ✅ Summary
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getSummary() {
        return ResponseEntity.ok(ApiResponse.success("Contract summary fetched", contractSummaryService.getSummary()));
    }

    // ✅ Active contracts
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<Contract>>> getActiveContracts() {
        return ResponseEntity.ok(ApiResponse.success("Active contracts fetched", contractSummaryService.getActiveContracts()));
    }

    // ✅ Expiring soon
    @GetMapping("/expiring")
    public ResponseEntity<ApiResponse<List<Contract>>> getExpiringContracts() {
        return ResponseEntity.ok(ApiResponse.success("Expiring contracts fetched", contractSummaryService.getExpiringContracts()));
    }

    // ✅ Expired
    @GetMapping("/expired")
    public ResponseEntity<ApiResponse<List<Contract>>> getExpiredContracts() {
        return ResponseEntity.ok(ApiResponse.success("Expired contracts fetched", contractSummaryService.getExpiredContracts()));
    }
}
