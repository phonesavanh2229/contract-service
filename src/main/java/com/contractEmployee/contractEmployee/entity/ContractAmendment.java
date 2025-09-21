package com.contractEmployee.contractEmployee.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "contract_amendment")
@NoArgsConstructor
public class ContractAmendment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "amendment_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contract_id", nullable = false)
    @JsonBackReference(value = "contract-amendments")
    private Contract contract;

    private LocalDate amendmentDate;
    private LocalDate effectiveDate;
    private String changeType;
    private String reason;
    private String changedBy;
    private String approvedBy;
    private String source;
    private String status;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
