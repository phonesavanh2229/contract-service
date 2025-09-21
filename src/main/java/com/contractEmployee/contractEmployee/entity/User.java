package com.contractEmployee.contractEmployee.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "username"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // ✅ ใช้ Long แทน Integer

    @Column(nullable = false, length = 50)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    // ✅ ผูกกับ Employee (เลือก optional = true ถ้า user ไม่จำเป็นต้องมี employee)
//    @ManyToOne(optional = true)
//    @JoinColumn(name = "employee_id")
//    private Employee employee;
    @ManyToOne
    @JoinColumn(name="employee_id", nullable=false)
    private Employee employee;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
