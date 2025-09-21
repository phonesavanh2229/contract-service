package com.contractEmployee.contractEmployee.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class IdentityCardDto {
    private String cardNumber;
    private String placeOfIssue;
    private String type;
    private LocalDate issueDate;
    private LocalDate expiryDate;
}
