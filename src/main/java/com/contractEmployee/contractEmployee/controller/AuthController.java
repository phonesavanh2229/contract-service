package com.contractEmployee.contractEmployee.controller;

import com.contractEmployee.contractEmployee.dto.response.AuthResponse;
import com.contractEmployee.contractEmployee.dto.LoginRequest;
import com.contractEmployee.contractEmployee.dto.RegisterRequest;
import com.contractEmployee.contractEmployee.entity.User;
import com.contractEmployee.contractEmployee.rep.UserRepository;
import com.contractEmployee.contractEmployee.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepo;

    /**
     * Register new user
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
        return ResponseEntity.ok(authService.register(req));
    }

    /**
     * Login user
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    /**
     * Refresh token
     */
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestParam("token") String refreshToken) {
        return ResponseEntity.ok(authService.refresh(refreshToken));
    }

    /**
     * Current authenticated user info
     */
    @GetMapping("/me")
    public ResponseEntity<Object> me(@AuthenticationPrincipal UserDetails principal) {
        User u = userRepo.findByUsername(principal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        var userInfo = new Object() {
            public final Long id = u.getId();
            public final String username = u.getUsername();
            public final String role = u.getRole().name();
            public final String createdAt = u.getCreatedAt().toString();
        };

        return ResponseEntity.ok(userInfo);
    }
}
