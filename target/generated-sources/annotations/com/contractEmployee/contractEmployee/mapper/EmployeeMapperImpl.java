package com.contractEmployee.contractEmployee.mapper;

import com.contractEmployee.contractEmployee.dto.BranchDto;
import com.contractEmployee.contractEmployee.dto.ContractFileDto;
import com.contractEmployee.contractEmployee.dto.CreateFullEmployeeRequest;
import com.contractEmployee.contractEmployee.dto.DepartmentBranchDto;
import com.contractEmployee.contractEmployee.dto.DepartmentDto;
import com.contractEmployee.contractEmployee.dto.EducationDto;
import com.contractEmployee.contractEmployee.dto.IdentityCardDto;
import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.dto.request.EmployeeRequest;
import com.contractEmployee.contractEmployee.dto.response.EmployeeResponseDto;
import com.contractEmployee.contractEmployee.dto.response.EmployeeSummaryDto;
import com.contractEmployee.contractEmployee.entity.Branch;
import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.entity.ContractFile;
import com.contractEmployee.contractEmployee.entity.ContractStatus;
import com.contractEmployee.contractEmployee.entity.ContractType;
import com.contractEmployee.contractEmployee.entity.Department;
import com.contractEmployee.contractEmployee.entity.DepartmentBranch;
import com.contractEmployee.contractEmployee.entity.Education;
import com.contractEmployee.contractEmployee.entity.Employee;
import com.contractEmployee.contractEmployee.entity.IdentityCard;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-21T20:55:33+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.10 (Oracle Corporation)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public EmployeeResponseDto toDto(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();

        employeeResponseDto.setBranch( branchToBranchDto( employee.getBranch() ) );
        employeeResponseDto.setDepartmentBranch( departmentBranchToDepartmentBranchDto( employee.getDepartmentBranch() ) );
        if ( employee.getId() != null ) {
            employeeResponseDto.setId( employee.getId().intValue() );
        }
        employeeResponseDto.setStaffCode( employee.getStaffCode() );
        employeeResponseDto.setFirstName( employee.getFirstName() );
        employeeResponseDto.setLastName( employee.getLastName() );
        employeeResponseDto.setGender( employee.getGender() );
        employeeResponseDto.setBirthday( employee.getBirthday() );
        employeeResponseDto.setPhone( employee.getPhone() );
        employeeResponseDto.setPhoneTwo( employee.getPhoneTwo() );
        employeeResponseDto.setEmail( employee.getEmail() );
        employeeResponseDto.setStatus( employee.getStatus() );
        employeeResponseDto.setStartWorking( employee.getStartWorking() );
        employeeResponseDto.setProvince( employee.getProvince() );
        employeeResponseDto.setDistrict( employee.getDistrict() );
        employeeResponseDto.setVillage( employee.getVillage() );
        employeeResponseDto.setIdentityCards( toIdentityCardDtos( employee.getIdentityCards() ) );
        employeeResponseDto.setEducations( toEducationDtos( employee.getEducations() ) );
        employeeResponseDto.setContracts( toContractDtos( employee.getContracts() ) );

        return employeeResponseDto;
    }

    @Override
    public EmployeeSummaryDto toSummaryDto(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeSummaryDto.EmployeeSummaryDtoBuilder employeeSummaryDto = EmployeeSummaryDto.builder();

        employeeSummaryDto.branchName( employeeBranchName( employee ) );
        employeeSummaryDto.departmentName( employeeDepartmentBranchDepartmentDepartmentName( employee ) );
        employeeSummaryDto.id( employee.getId() );
        employeeSummaryDto.staffCode( employee.getStaffCode() );
        employeeSummaryDto.firstName( employee.getFirstName() );
        employeeSummaryDto.lastName( employee.getLastName() );
        employeeSummaryDto.phone( employee.getPhone() );
        employeeSummaryDto.email( employee.getEmail() );
        if ( employee.getStatus() != null ) {
            employeeSummaryDto.status( employee.getStatus().name() );
        }

        return employeeSummaryDto.build();
    }

    @Override
    public IdentityCardDto toDto(IdentityCard identityCard) {
        if ( identityCard == null ) {
            return null;
        }

        IdentityCardDto identityCardDto = new IdentityCardDto();

        identityCardDto.setCardNumber( identityCard.getCardNumber() );
        identityCardDto.setPlaceOfIssue( identityCard.getPlaceOfIssue() );
        identityCardDto.setType( identityCard.getType() );
        identityCardDto.setIssueDate( identityCard.getIssueDate() );
        identityCardDto.setExpiryDate( identityCard.getExpiryDate() );

        return identityCardDto;
    }

    @Override
    public EducationDto toDto(Education education) {
        if ( education == null ) {
            return null;
        }

        EducationDto educationDto = new EducationDto();

        educationDto.setInstitute( education.getInstitute() );
        educationDto.setDegree( education.getDegree() );
        educationDto.setFieldOfStudy( education.getFieldOfStudy() );
        educationDto.setStartDate( education.getStartDate() );
        educationDto.setEndDate( education.getEndDate() );

        return educationDto;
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
    public CreateContractRequest toDto(Contract contract) {
        if ( contract == null ) {
            return null;
        }

        CreateContractRequest createContractRequest = new CreateContractRequest();

        createContractRequest.setId( contract.getId() );
        createContractRequest.setContractNumber( contract.getContractNumber() );
        if ( contract.getContractType() != null ) {
            createContractRequest.setContractType( contract.getContractType().name() );
        }
        createContractRequest.setStartDate( contract.getStartDate() );
        createContractRequest.setEndDate( contract.getEndDate() );
        if ( contract.getStatus() != null ) {
            createContractRequest.setStatus( contract.getStatus().name() );
        }
        createContractRequest.setContractFiles( toContractFileDtos( contract.getContractFiles() ) );

        return createContractRequest;
    }

    @Override
    public List<IdentityCardDto> toIdentityCardDtos(List<IdentityCard> cards) {
        if ( cards == null ) {
            return null;
        }

        List<IdentityCardDto> list = new ArrayList<IdentityCardDto>( cards.size() );
        for ( IdentityCard identityCard : cards ) {
            list.add( toDto( identityCard ) );
        }

        return list;
    }

    @Override
    public List<EducationDto> toEducationDtos(List<Education> educations) {
        if ( educations == null ) {
            return null;
        }

        List<EducationDto> list = new ArrayList<EducationDto>( educations.size() );
        for ( Education education : educations ) {
            list.add( toDto( education ) );
        }

        return list;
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
    public List<CreateContractRequest> toContractDtos(List<Contract> contracts) {
        if ( contracts == null ) {
            return null;
        }

        List<CreateContractRequest> list = new ArrayList<CreateContractRequest>( contracts.size() );
        for ( Contract contract : contracts ) {
            list.add( toDto( contract ) );
        }

        return list;
    }

    @Override
    public Employee toEntity(CreateFullEmployeeRequest request) {
        if ( request == null ) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.builder();

        employee.staffCode( request.getStaffCode() );
        employee.firstName( request.getFirstName() );
        employee.lastName( request.getLastName() );
        employee.gender( request.getGender() );
        employee.birthday( request.getBirthday() );
        employee.phone( request.getPhone() );
        employee.phoneTwo( request.getPhoneTwo() );
        employee.email( request.getEmail() );
        employee.startWorking( request.getStartWorking() );
        employee.status( request.getStatus() );
        employee.province( request.getProvince() );
        employee.district( request.getDistrict() );
        employee.village( request.getVillage() );
        employee.identityCards( identityCardDtoListToIdentityCardList( request.getIdentityCards() ) );
        employee.educations( educationDtoListToEducationList( request.getEducations() ) );

        return employee.build();
    }

    @Override
    public Employee toEntity(EmployeeRequest request) {
        if ( request == null ) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.builder();

        employee.staffCode( request.getStaffCode() );
        employee.firstName( request.getFirstName() );
        employee.lastName( request.getLastName() );
        employee.gender( request.getGender() );
        employee.birthday( request.getBirthday() );
        employee.phone( request.getPhone() );
        employee.phoneTwo( request.getPhoneTwo() );
        employee.email( request.getEmail() );
        employee.startWorking( request.getStartWorking() );
        employee.status( request.getStatus() );
        employee.province( request.getProvince() );
        employee.district( request.getDistrict() );
        employee.village( request.getVillage() );

        return employee.build();
    }

    @Override
    public IdentityCard toEntity(IdentityCardDto dto) {
        if ( dto == null ) {
            return null;
        }

        IdentityCard identityCard = new IdentityCard();

        identityCard.setCardNumber( dto.getCardNumber() );
        identityCard.setPlaceOfIssue( dto.getPlaceOfIssue() );
        identityCard.setType( dto.getType() );
        identityCard.setIssueDate( dto.getIssueDate() );
        identityCard.setExpiryDate( dto.getExpiryDate() );

        return identityCard;
    }

    @Override
    public Education toEntity(EducationDto dto) {
        if ( dto == null ) {
            return null;
        }

        Education education = new Education();

        education.setInstitute( dto.getInstitute() );
        education.setDegree( dto.getDegree() );
        education.setFieldOfStudy( dto.getFieldOfStudy() );
        education.setStartDate( dto.getStartDate() );
        education.setEndDate( dto.getEndDate() );

        return education;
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
    public Contract toEntity(CreateContractRequest dto) {
        if ( dto == null ) {
            return null;
        }

        Contract.ContractBuilder contract = Contract.builder();

        contract.id( dto.getId() );
        contract.contractNumber( dto.getContractNumber() );
        if ( dto.getContractType() != null ) {
            contract.contractType( Enum.valueOf( ContractType.class, dto.getContractType() ) );
        }
        contract.startDate( dto.getStartDate() );
        contract.endDate( dto.getEndDate() );
        if ( dto.getStatus() != null ) {
            contract.status( Enum.valueOf( ContractStatus.class, dto.getStatus() ) );
        }
        contract.contractFiles( contractFileDtoListToContractFileList( dto.getContractFiles() ) );

        return contract.build();
    }

    protected BranchDto branchToBranchDto(Branch branch) {
        if ( branch == null ) {
            return null;
        }

        BranchDto branchDto = new BranchDto();

        branchDto.setId( branch.getId() );
        branchDto.setName( branch.getName() );
        if ( branch.getIsMainBranch() != null ) {
            branchDto.setMainBranch( branch.getIsMainBranch() );
        }

        return branchDto;
    }

    protected DepartmentDto departmentToDepartmentDto(Department department) {
        if ( department == null ) {
            return null;
        }

        DepartmentDto departmentDto = new DepartmentDto();

        if ( department.getId() != null ) {
            departmentDto.setId( department.getId().intValue() );
        }
        departmentDto.setDepartmentName( department.getDepartmentName() );
        departmentDto.setLocation( department.getLocation() );

        return departmentDto;
    }

    protected BranchDto branchToBranchDto1(Branch branch) {
        if ( branch == null ) {
            return null;
        }

        BranchDto branchDto = new BranchDto();

        branchDto.setId( branch.getId() );
        branchDto.setName( branch.getName() );
        if ( branch.getIsMainBranch() != null ) {
            branchDto.setMainBranch( branch.getIsMainBranch() );
        }

        return branchDto;
    }

    protected DepartmentBranchDto departmentBranchToDepartmentBranchDto(DepartmentBranch departmentBranch) {
        if ( departmentBranch == null ) {
            return null;
        }

        DepartmentBranchDto departmentBranchDto = new DepartmentBranchDto();

        departmentBranchDto.setDepartment( departmentToDepartmentDto( departmentBranch.getDepartment() ) );
        departmentBranchDto.setBranch( branchToBranchDto1( departmentBranch.getBranch() ) );
        if ( departmentBranch.getId() != null ) {
            departmentBranchDto.setId( departmentBranch.getId().intValue() );
        }

        return departmentBranchDto;
    }

    private String employeeBranchName(Employee employee) {
        if ( employee == null ) {
            return null;
        }
        Branch branch = employee.getBranch();
        if ( branch == null ) {
            return null;
        }
        String name = branch.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private String employeeDepartmentBranchDepartmentDepartmentName(Employee employee) {
        if ( employee == null ) {
            return null;
        }
        DepartmentBranch departmentBranch = employee.getDepartmentBranch();
        if ( departmentBranch == null ) {
            return null;
        }
        Department department = departmentBranch.getDepartment();
        if ( department == null ) {
            return null;
        }
        String departmentName = department.getDepartmentName();
        if ( departmentName == null ) {
            return null;
        }
        return departmentName;
    }

    protected List<IdentityCard> identityCardDtoListToIdentityCardList(List<IdentityCardDto> list) {
        if ( list == null ) {
            return null;
        }

        List<IdentityCard> list1 = new ArrayList<IdentityCard>( list.size() );
        for ( IdentityCardDto identityCardDto : list ) {
            list1.add( toEntity( identityCardDto ) );
        }

        return list1;
    }

    protected List<Education> educationDtoListToEducationList(List<EducationDto> list) {
        if ( list == null ) {
            return null;
        }

        List<Education> list1 = new ArrayList<Education>( list.size() );
        for ( EducationDto educationDto : list ) {
            list1.add( toEntity( educationDto ) );
        }

        return list1;
    }

    protected List<ContractFile> contractFileDtoListToContractFileList(List<ContractFileDto> list) {
        if ( list == null ) {
            return null;
        }

        List<ContractFile> list1 = new ArrayList<ContractFile>( list.size() );
        for ( ContractFileDto contractFileDto : list ) {
            list1.add( toEntity( contractFileDto ) );
        }

        return list1;
    }
}
