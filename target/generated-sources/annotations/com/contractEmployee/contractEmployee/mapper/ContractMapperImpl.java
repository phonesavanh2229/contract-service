package com.contractEmployee.contractEmployee.mapper;

import com.contractEmployee.contractEmployee.dto.ContractFileDto;
import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.dto.response.ContractResponseDto;
import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.entity.ContractFile;
import com.contractEmployee.contractEmployee.entity.ContractStatus;
import com.contractEmployee.contractEmployee.entity.ContractType;
import com.contractEmployee.contractEmployee.entity.Employee;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-21T20:55:34+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.10 (Oracle Corporation)"
)
@Component
public class ContractMapperImpl implements ContractMapper {

    @Override
    public Contract toEntity(CreateContractRequest request) {
        if ( request == null ) {
            return null;
        }

        Contract.ContractBuilder contract = Contract.builder();

        contract.id( request.getId() );
        contract.contractNumber( request.getContractNumber() );
        if ( request.getContractType() != null ) {
            contract.contractType( Enum.valueOf( ContractType.class, request.getContractType() ) );
        }
        contract.startDate( request.getStartDate() );
        contract.endDate( request.getEndDate() );
        if ( request.getStatus() != null ) {
            contract.status( Enum.valueOf( ContractStatus.class, request.getStatus() ) );
        }
        contract.contractFiles( toContractFiles( request.getContractFiles() ) );

        return contract.build();
    }

    @Override
    public ContractResponseDto toResponseDto(Contract contract) {
        if ( contract == null ) {
            return null;
        }

        ContractResponseDto.ContractResponseDtoBuilder contractResponseDto = ContractResponseDto.builder();

        contractResponseDto.employeeId( contractEmployeeId( contract ) );
        contractResponseDto.previousContractId( contractPreviousContractId( contract ) );
        contractResponseDto.id( contract.getId() );
        contractResponseDto.contractNumber( contract.getContractNumber() );
        if ( contract.getContractType() != null ) {
            contractResponseDto.contractType( contract.getContractType().name() );
        }
        contractResponseDto.startDate( contract.getStartDate() );
        contractResponseDto.endDate( contract.getEndDate() );
        if ( contract.getStatus() != null ) {
            contractResponseDto.status( contract.getStatus().name() );
        }
        contractResponseDto.contractFiles( toContractFileDtos( contract.getContractFiles() ) );

        return contractResponseDto.build();
    }

    @Override
    public ContractFileDto toDto(ContractFile file) {
        if ( file == null ) {
            return null;
        }

        ContractFileDto.ContractFileDtoBuilder contractFileDto = ContractFileDto.builder();

        contractFileDto.id( file.getId() );
        contractFileDto.fileName( file.getFileName() );
        contractFileDto.filePath( file.getFilePath() );
        contractFileDto.fileType( file.getFileType() );

        return contractFileDto.build();
    }

    @Override
    public ContractFile toEntity(ContractFileDto dto) {
        if ( dto == null ) {
            return null;
        }

        ContractFile.ContractFileBuilder contractFile = ContractFile.builder();

        contractFile.id( dto.getId() );
        contractFile.fileName( dto.getFileName() );
        contractFile.filePath( dto.getFilePath() );
        contractFile.fileType( dto.getFileType() );

        return contractFile.build();
    }

    @Override
    public List<ContractFileDto> toContractFileDtos(List<ContractFile> files) {
        if ( files == null ) {
            return null;
        }

        List<ContractFileDto> list = new ArrayList<ContractFileDto>( files.size() );
        for ( ContractFile contractFile : files ) {
            list.add( toDto( contractFile ) );
        }

        return list;
    }

    @Override
    public List<ContractFile> toContractFiles(List<ContractFileDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<ContractFile> list = new ArrayList<ContractFile>( dtos.size() );
        for ( ContractFileDto contractFileDto : dtos ) {
            list.add( toEntity( contractFileDto ) );
        }

        return list;
    }

    @Override
    public List<ContractResponseDto> toResponseDtos(List<Contract> contracts) {
        if ( contracts == null ) {
            return null;
        }

        List<ContractResponseDto> list = new ArrayList<ContractResponseDto>( contracts.size() );
        for ( Contract contract : contracts ) {
            list.add( toResponseDto( contract ) );
        }

        return list;
    }

    private Long contractEmployeeId(Contract contract) {
        if ( contract == null ) {
            return null;
        }
        Employee employee = contract.getEmployee();
        if ( employee == null ) {
            return null;
        }
        Long id = employee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long contractPreviousContractId(Contract contract) {
        if ( contract == null ) {
            return null;
        }
        Contract previousContract = contract.getPreviousContract();
        if ( previousContract == null ) {
            return null;
        }
        Long id = previousContract.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
