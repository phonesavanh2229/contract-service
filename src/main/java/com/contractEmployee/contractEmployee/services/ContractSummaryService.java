package com.contractEmployee.contractEmployee.services;

import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.entity.ContractStatus;
import com.contractEmployee.contractEmployee.rep.ContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ContractSummaryService {

    private final ContractRepository contractRepository;

    public Map<String, Long> getSummary() {
        LocalDate today = LocalDate.now();
        LocalDate expiringThreshold = today.plusMonths(1); // ✅ ถือว่า "expiring soon" = 30 วันก่อนหมดอายุ

        long active = contractRepository.countByStatus(ContractStatus.ACTIVE);

        long expired = contractRepository.countByStatus(ContractStatus.EXPIRED);

        long expiringSoon = contractRepository.countByStatusAndEndDateBetween(
                ContractStatus.ACTIVE, today, expiringThreshold);

        Map<String, Long> result = new HashMap<>();
        result.put("activeContracts", active);
        result.put("expiringSoonContracts", expiringSoon);
        result.put("expiredContracts", expired);
        return result;
    }

    public List<Contract> getActiveContracts() {
        return contractRepository.findByStatus(ContractStatus.ACTIVE);
    }

    public List<Contract> getExpiringContracts() {
        LocalDate today = LocalDate.now();
        LocalDate expiringThreshold = today.plusMonths(1);
        return contractRepository.findByStatusAndEndDateBetween(ContractStatus.ACTIVE, today, expiringThreshold);
    }

    public List<Contract> getExpiredContracts() {
        return contractRepository.findByStatus(ContractStatus.EXPIRED);
    }
}
