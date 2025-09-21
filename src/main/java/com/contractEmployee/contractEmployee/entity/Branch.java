package com.contractEmployee.contractEmployee.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "branch")
@Data
@NoArgsConstructor
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "is_main_branch")
    private Boolean isMainBranch;

    @ManyToOne
    @JoinColumn(name = "district_id")
    private District district;

}
