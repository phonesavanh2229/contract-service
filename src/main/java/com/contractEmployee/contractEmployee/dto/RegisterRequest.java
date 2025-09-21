package com.contractEmployee.contractEmployee.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import com.contractEmployee.contractEmployee.entity.Role;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    private Long employeeId;
    @NotBlank
    @Size(min=3, max=50)
    private String username;

    @NotBlank @Size(min=6, max=100)
    private String password;

    // optional; default ROLE_USER if null
    private Role role;
}