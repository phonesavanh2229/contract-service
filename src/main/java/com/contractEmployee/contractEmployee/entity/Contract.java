package com.contractEmployee.contractEmployee.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(exclude = {"employee", "previousContract", "contractFiles", "amendments"})
@Entity
@Table(name = "contract")
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contract_id")
    private Long id; // ✅ ใช้ Long ปลอดภัยกว่า

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    @JsonBackReference(value = "employee-contracts")
    private Employee employee;

    @Column(name = "contract_number", nullable = false, unique = true)
    private String contractNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "contract_type", nullable = false)
    private ContractType contractType; // ✅ ใช้ enum แทน String

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ContractStatus status;

    @ManyToOne
    @JoinColumn(name = "previous_contract_id")
    private Contract previousContract;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "contract-files")
    @Builder.Default
    private List<ContractFile> contractFiles = new ArrayList<>();

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "contract-amendments")
    @Builder.Default
    private List<ContractAmendment> amendments = new ArrayList<>();
}
