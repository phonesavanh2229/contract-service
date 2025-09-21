package com.contractEmployee.contractEmployee.dto.response;

import com.contractEmployee.contractEmployee.dto.ContractFileDto;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractResponseDto {
    private Long id;
    private String contractNumber;
    private String contractType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    private Long employeeId;
    private Long previousContractId;

    private List<ContractFileDto> contractFiles;
}
