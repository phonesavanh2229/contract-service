package com.contractEmployee.contractEmployee.services.impl;

import com.contractEmployee.contractEmployee.dto.CreateFullEmployeeRequest;
import com.contractEmployee.contractEmployee.dto.request.EmployeeRequest;
import com.contractEmployee.contractEmployee.dto.response.EmployeeResponseDto;
import com.contractEmployee.contractEmployee.dto.response.EmployeeSummaryDto;
import com.contractEmployee.contractEmployee.entity.*;
import com.contractEmployee.contractEmployee.mapper.EmployeeMapper;
import com.contractEmployee.contractEmployee.rep.*;
import com.contractEmployee.contractEmployee.services.EmployeeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BranchRepository branchRepository;
    private final DepartmentBranchRepository departmentBranchRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public Page<EmployeeSummaryDto> findAllSummaries(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(employeeMapper::toSummaryDto);
    }

    @Override
    @Transactional
    public EmployeeResponseDto createEmployee(EmployeeRequest request) {
        if (employeeRepository.existsByStaffCode(request.getStaffCode())) {
            throw new RuntimeException("StaffCode already exists: " + request.getStaffCode());
        }
        Employee employee = employeeMapper.toEntity(request);

        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found id=" + request.getBranchId()));
        employee.setBranch(branch);

        DepartmentBranch deptBranch = departmentBranchRepository.findById(request.getDepartmentBranchId())
                .orElseThrow(() -> new RuntimeException("DepartmentBranch not found id=" + request.getDepartmentBranchId()));
        employee.setDepartmentBranch(deptBranch);

        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toDto(saved);
    }

    @Override
    @Transactional
    public EmployeeResponseDto createFullEmployee(CreateFullEmployeeRequest request) {
        Employee employee = employeeMapper.toEntity(request);

        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found id=" + request.getBranchId()));
        employee.setBranch(branch);

        DepartmentBranch deptBranch = departmentBranchRepository.findById(request.getDepartmentBranchId())
                .orElseThrow(() -> new RuntimeException("DepartmentBranch not found id=" + request.getDepartmentBranchId()));
        employee.setDepartmentBranch(deptBranch);

        if (employee.getIdentityCards() != null) {
            employee.getIdentityCards().forEach(card -> card.setEmployee(employee));
        }
        if (employee.getEducations() != null) {
            employee.getEducations().forEach(edu -> edu.setEmployee(employee));
        }

        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toDto(saved);
    }

    @Override
    public EmployeeResponseDto findById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found id=" + id));
        return employeeMapper.toDto(employee);
    }

    @Override
    public List<EmployeeResponseDto> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public EmployeeResponseDto updateEmployee(Long id, CreateFullEmployeeRequest request) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found id=" + id));

        Employee updated = employeeMapper.toEntity(request);
        updated.setId(existing.getId());

        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found id=" + request.getBranchId()));
        updated.setBranch(branch);

        DepartmentBranch deptBranch = departmentBranchRepository.findById(request.getDepartmentBranchId())
                .orElseThrow(() -> new RuntimeException("DepartmentBranch not found id=" + request.getDepartmentBranchId()));
        updated.setDepartmentBranch(deptBranch);

        Employee saved = employeeRepository.save(updated);
        return employeeMapper.toDto(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found id=" + id);
        }
        employeeRepository.deleteById(id);
    }
    @Override
    public Page<EmployeeResponseDto> findAllFull(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(employeeMapper::toDto); // full mapping
    }
}
