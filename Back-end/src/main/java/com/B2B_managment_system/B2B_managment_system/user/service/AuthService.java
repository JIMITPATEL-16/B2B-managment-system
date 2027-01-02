package com.B2B_managment_system.B2B_managment_system.user.service;

import com.B2B_managment_system.B2B_managment_system.common.exception.BadRequestException;
import com.B2B_managment_system.B2B_managment_system.common.exception.ConflictException;
import com.B2B_managment_system.B2B_managment_system.common.exception.UnauthorizedException;
import com.B2B_managment_system.B2B_managment_system.config.AppUserPrincipal;
import com.B2B_managment_system.B2B_managment_system.config.JwtService;
import com.B2B_managment_system.B2B_managment_system.user.dto.AuthResponse;
import com.B2B_managment_system.B2B_managment_system.user.dto.LoginRequest;
import com.B2B_managment_system.B2B_managment_system.user.dto.RegisterRequest;
import com.B2B_managment_system.B2B_managment_system.user.dto.UserResponse;
import com.B2B_managment_system.B2B_managment_system.user.entity.User;
import com.B2B_managment_system.B2B_managment_system.user.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String normalizedEmail = User.normalizeEmail(request.email());
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new ConflictException("An account with this email already exists");
        }

        boolean isBuyer = request.isBuyer() == null || request.isBuyer();
        boolean isSeller = Boolean.TRUE.equals(request.isSeller());
        if (!isBuyer && !isSeller) {
            throw new BadRequestException("At least one role (isBuyer or isSeller) must be true");
        }

        String passwordHash = passwordEncoder.encode(request.password());
        User user = new User(request.name().trim(), normalizedEmail, passwordHash, isBuyer, isSeller);
        User saved = userRepository.save(user);

        String token = jwtService.generateToken(saved);
        return AuthResponse.bearer(token, jwtService.getExpirationMs(), UserResponse.from(saved));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String normalizedEmail = User.normalizeEmail(request.email());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(normalizedEmail, request.password())
        );

        if (!(authentication.getPrincipal() instanceof AppUserPrincipal principal)) {
            throw new UnauthorizedException("Authentication failed");
        }

        User user = principal.getUser();
        String token = jwtService.generateToken(user);
        return AuthResponse.bearer(token, jwtService.getExpirationMs(), UserResponse.from(user));
    }

    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(AppUserPrincipal principal) {
        if (principal == null) {
            throw new UnauthorizedException("Authentication is required");
        }
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new UnauthorizedException("User account no longer exists"));
        return UserResponse.from(user);
    }
}
