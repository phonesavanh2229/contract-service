package com.contractEmployee.contractEmployee.mapper;

import com.contractEmployee.contractEmployee.dto.ContractFileDto;
import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.dto.response.ContractResponseDto;
import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.entity.ContractFile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ContractMapper {

    // ✅ Request → Entity
    @Mapping(target = "previousContract", ignore = true) // previousContract จะ set ใน service
    Contract toEntity(CreateContractRequest request);

    // ✅ Entity → Response
    @Mapping(source = "employee.id", target = "employeeId")
    @Mapping(source = "previousContract.id", target = "previousContractId")
    ContractResponseDto toResponseDto(Contract contract);

    // ✅ Map ContractFile ↔ ContractFileDto
    ContractFileDto toDto(ContractFile file);
    ContractFile toEntity(ContractFileDto dto);

    List<ContractFileDto> toContractFileDtos(List<ContractFile> files);
    List<ContractFile> toContractFiles(List<ContractFileDto> dtos);

    List<ContractResponseDto> toResponseDtos(List<Contract> contracts);
}
