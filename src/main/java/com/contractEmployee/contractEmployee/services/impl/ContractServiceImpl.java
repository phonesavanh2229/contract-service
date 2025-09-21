package com.contractEmployee.contractEmployee.services.impl;

import com.contractEmployee.contractEmployee.dto.request.CreateContractRequest;
import com.contractEmployee.contractEmployee.dto.response.ContractResponseDto;
import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.entity.ContractFile;
import com.contractEmployee.contractEmployee.entity.ContractStatus;
import com.contractEmployee.contractEmployee.entity.Employee;
import com.contractEmployee.contractEmployee.mapper.ContractMapper;
import com.contractEmployee.contractEmployee.rep.ContractFileRepository;
import com.contractEmployee.contractEmployee.rep.ContractRepository;
import com.contractEmployee.contractEmployee.rep.EmployeeRepository;
import com.contractEmployee.contractEmployee.services.ContractService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private static final String CONTRACT_PREFIX = "CTR-";

    private final ContractRepository contractRepository;
    private final EmployeeRepository employeeRepository;
    private final ContractFileRepository contractFileRepository;
    private final ContractMapper contractMapper;

    // ✅ สร้าง contract ใหม่
    @Override
    @Transactional
    public ContractResponseDto createContract(Long employeeId, CreateContractRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found id=" + employeeId));

        boolean existsActive = contractRepository.existsByEmployeeIdAndStatus(employeeId, ContractStatus.ACTIVE);
        if (existsActive) {
            throw new RuntimeException("Employee already has an ACTIVE contract");
        }

        Contract contract = contractMapper.toEntity(request);
        contract.setId(null);
        contract.setEmployee(employee);

        if (isBlank(contract.getContractNumber())) {
            contract.setContractNumber(generateContractNumber());
        }

        contract.setStatus(ContractStatus.ACTIVE);

        if (contract.getContractFiles() != null) {
            for (ContractFile file : contract.getContractFiles()) {
                boolean fileExists = contractFileRepository
                        .existsByContractIdAndFileName(contract.getId(), file.getFileName());
                if (fileExists) {
                    throw new RuntimeException("Duplicate file name in this contract: " + file.getFileName());
                }
                file.setContract(contract);
            }
        }

        Contract saved = contractRepository.save(contract);
        return contractMapper.toResponseDto(saved);
    }

    // ✅ ต่ออายุ contract (renew)
    @Override
    @Transactional
    public ContractResponseDto renewContract(Long employeeId, CreateContractRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found id=" + employeeId));

        Contract previous = contractRepository.findById(request.getPreviousContractId())
                .orElseThrow(() -> new RuntimeException("Previous contract not found id=" + request.getPreviousContractId()));

        previous.setStatus(ContractStatus.EXPIRED);
        contractRepository.save(previous);

        Contract newContract = contractMapper.toEntity(request);
        newContract.setId(null);
        newContract.setEmployee(employee);
        newContract.setPreviousContract(previous);

        if (isBlank(newContract.getContractNumber())) {
            newContract.setContractNumber(generateContractNumber());
        }

        newContract.setStatus(ContractStatus.ACTIVE);

        setBackReferenceFiles(newContract);

        Contract saved = contractRepository.save(newContract);
        return contractMapper.toResponseDto(saved);
    }

    // ✅ ดึง contracts ตาม employee
    @Override
    public List<ContractResponseDto> getContractsByEmployee(Long employeeId) {
        return contractRepository.findByEmployeeId(employeeId)
                .stream()
                .map(contractMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    // ================= Helpers =================

    private void setBackReferenceFiles(Contract contract) {
        if (contract.getContractFiles() != null) {
            contract.getContractFiles().forEach(file -> file.setContract(contract));
        }
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    private String generateContractNumber() {
        List<Contract> contracts = contractRepository.findAll();
        int lastNumber = contracts.stream()
                .map(Contract::getContractNumber)
                .filter(num -> num != null && num.startsWith(CONTRACT_PREFIX + LocalDate.now().getYear()))
                .map(num -> num.substring(num.lastIndexOf("-") + 1))
                .mapToInt(Integer::parseInt)
                .max()
                .orElse(0);

        int next = lastNumber + 1;
        return CONTRACT_PREFIX + LocalDate.now().getYear() + "-" + String.format("%04d", next);
    }
}
