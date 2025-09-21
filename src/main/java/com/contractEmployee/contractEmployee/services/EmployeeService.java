package com.contractEmployee.contractEmployee.services;

import com.contractEmployee.contractEmployee.dto.CreateFullEmployeeRequest;
import com.contractEmployee.contractEmployee.dto.request.EmployeeRequest;
import com.contractEmployee.contractEmployee.dto.response.EmployeeResponseDto;
import com.contractEmployee.contractEmployee.dto.response.EmployeeSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {

    Page<EmployeeSummaryDto> findAllSummaries(Pageable pageable);
    EmployeeResponseDto createEmployee(EmployeeRequest request);

    EmployeeResponseDto createFullEmployee(CreateFullEmployeeRequest request);

    EmployeeResponseDto findById(Long id);
    Page<EmployeeResponseDto> findAllFull(Pageable pageable);

    List<EmployeeResponseDto> findAll();

    EmployeeResponseDto updateEmployee(Long id, CreateFullEmployeeRequest request);

    void deleteById(Long id);
}
