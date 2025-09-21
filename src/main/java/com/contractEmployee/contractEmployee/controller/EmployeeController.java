package com.contractEmployee.contractEmployee.controller;

import com.contractEmployee.contractEmployee.dto.response.ApiResponse;
import com.contractEmployee.contractEmployee.dto.CreateFullEmployeeRequest;
import com.contractEmployee.contractEmployee.dto.request.EmployeeRequest;
import com.contractEmployee.contractEmployee.dto.response.EmployeeResponseDto;
import com.contractEmployee.contractEmployee.dto.response.EmployeeSummaryDto;
import com.contractEmployee.contractEmployee.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // ✅ Create Employee แบบปกติ
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> create(@RequestBody EmployeeRequest request) {
        EmployeeResponseDto dto = employeeService.createEmployee(request);
        return ResponseEntity.ok(ApiResponse.success("Employee created successfully", dto));
    }

    // ✅ Create Employee + IdentityCard/Education
    @PostMapping("/full")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> createFullEmployee(
            @RequestBody CreateFullEmployeeRequest request) {
        EmployeeResponseDto dto = employeeService.createFullEmployee(request);
        return ResponseEntity.ok(ApiResponse.success("Full employee created successfully", dto));
    }

    // ✅ Get Employee by Id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> getById(@PathVariable Long id) {
        EmployeeResponseDto dto = employeeService.findById(id);
        return ResponseEntity.ok(ApiResponse.success("Employee fetched successfully", dto));
    }

    // ✅ Get All Employees (Full)
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> getAll() {
        List<EmployeeResponseDto> list = employeeService.findAll();
        return ResponseEntity.ok(ApiResponse.success("All employees fetched successfully", list));
    }

    // ✅ Get All Employees (Summary + Pagination)
    @GetMapping("/summaries")
    public ResponseEntity<ApiResponse<Page<EmployeeSummaryDto>>> getSummaries(Pageable pageable) {
        Page<EmployeeSummaryDto> page = employeeService.findAllSummaries(pageable);
        return ResponseEntity.ok(ApiResponse.success("Employee summaries fetched successfully", page));
    }

    // ✅ Get All Employees (Full + Pagination)
    @GetMapping("/full")
    public ResponseEntity<ApiResponse<Page<EmployeeResponseDto>>> getAllFull(Pageable pageable) {
        Page<EmployeeResponseDto> page = employeeService.findAllFull(pageable);
        return ResponseEntity.ok(ApiResponse.success("Employees full fetched successfully", page));
    }

    // ✅ Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> update(
            @PathVariable Long id,
            @RequestBody CreateFullEmployeeRequest request) {
        EmployeeResponseDto dto = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(ApiResponse.success("Employee updated successfully", dto));
    }

    // ✅ Delete Employee
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        employeeService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted successfully", null));
    }
}
