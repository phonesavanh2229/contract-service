package com.contractEmployee.contractEmployee.security;

import com.contractEmployee.contractEmployee.dto.response.AuthResponse;
import com.contractEmployee.contractEmployee.dto.LoginRequest;
import com.contractEmployee.contractEmployee.dto.RegisterRequest;
import com.contractEmployee.contractEmployee.entity.Role;
import com.contractEmployee.contractEmployee.entity.User;
import com.contractEmployee.contractEmployee.rep.UserRepository;
import com.contractEmployee.contractEmployee.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Primary
@RequiredArgsConstructor
public class EmployeeAuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public AuthResponse login(LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );

        UserDetails principal = (UserDetails) auth.getPrincipal();
        var user = userRepo.findByUsername(principal.getUsername())
                .orElseThrow(() -> new IllegalStateException("User not found after auth"));

        String accessToken  = jwtUtil.generateAccessToken(user.getUsername(), user.getRole().name());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public AuthResponse register(RegisterRequest req) {
        var user = User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(Role.ROLE_USER) // ✅ enum, not String
                .build();

        userRepo.save(user);

        String accessToken  = jwtUtil.generateAccessToken(user.getUsername(), user.getRole().name());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
