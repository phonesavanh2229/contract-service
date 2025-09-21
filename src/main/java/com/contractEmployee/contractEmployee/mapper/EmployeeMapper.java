package com.contractEmployee.contractEmployee.mapper;

import com.contractEmployee.contractEmployee.dto.ContractFileDto;
import com.contractEmployee.contractEmployee.dto.EducationDto;
import com.contractEmployee.contractEmployee.dto.IdentityCardDto;
import com.contractEmployee.contractEmployee.dto.CreateFullEmployeeRequest;
import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.dto.request.EmployeeRequest;
import com.contractEmployee.contractEmployee.dto.response.EmployeeResponseDto;
import com.contractEmployee.contractEmployee.dto.response.EmployeeSummaryDto;
import com.contractEmployee.contractEmployee.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeMapper {

    // --- Entity → Full DTO ---
    @Mapping(source = "branch.id", target = "branch.id")
    @Mapping(source = "branch.name", target = "branch.name")
    @Mapping(source = "branch.isMainBranch", target = "branch.mainBranch")
    @Mapping(source = "departmentBranch.id", target = "departmentBranch.id")
    @Mapping(source = "departmentBranch.department.id", target = "departmentBranch.department.id")
    @Mapping(source = "departmentBranch.department.departmentName", target = "departmentBranch.department.departmentName")
    @Mapping(source = "departmentBranch.department.location", target = "departmentBranch.department.location")
    @Mapping(source = "departmentBranch.branch.id", target = "departmentBranch.branch.id")
    @Mapping(source = "departmentBranch.branch.name", target = "departmentBranch.branch.name")
    @Mapping(source = "departmentBranch.branch.isMainBranch", target = "departmentBranch.branch.mainBranch")
    EmployeeResponseDto toDto(Employee employee);

    // --- Entity → Summary DTO ---
    @Mapping(source = "branch.name", target = "branchName")
    @Mapping(source = "departmentBranch.department.departmentName", target = "departmentName")
    EmployeeSummaryDto toSummaryDto(Employee employee);

    // --- Sub entities ---
    IdentityCardDto toDto(IdentityCard identityCard);
    EducationDto toDto(Education education);
    ContractFileDto toDto(ContractFile file);
    CreateContractRequest toDto(Contract contract);   // ✅ เพิ่ม mapping contract → CreateContractRequest

    List<IdentityCardDto> toIdentityCardDtos(List<IdentityCard> cards);
    List<EducationDto> toEducationDtos(List<Education> educations);
    List<ContractFileDto> toContractFileDtos(List<ContractFile> files);
    List<CreateContractRequest> toContractDtos(List<Contract> contracts); // ✅ เพิ่ม mapping list

    // --- DTO → Entity ---
    Employee toEntity(CreateFullEmployeeRequest request);
    Employee toEntity(EmployeeRequest request);

    IdentityCard toEntity(IdentityCardDto dto);
    Education toEntity(EducationDto dto);
    ContractFile toEntity(ContractFileDto dto);
    Contract toEntity(CreateContractRequest dto); // ✅ mapping ย้อนกลับ
}
