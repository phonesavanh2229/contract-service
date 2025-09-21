package com.contractEmployee.contractEmployee.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractFileDto {
    private Long id;
    private String fileName;
    private String filePath;
    private String fileType;
}
