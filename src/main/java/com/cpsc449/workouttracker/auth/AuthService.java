package com.cpsc449.workouttracker.auth;

import com.cpsc449.workouttracker.auth.dto.AuthResponse;
import com.cpsc449.workouttracker.auth.dto.LoginRequest;
import com.cpsc449.workouttracker.auth.dto.RegisterRequest;
import com.cpsc449.workouttracker.exception.ConflictException;
import com.cpsc449.workouttracker.exception.InvalidCredentialsException;
import com.cpsc449.workouttracker.security.JwtService;
import com.cpsc449.workouttracker.user.User;
import com.cpsc449.workouttracker.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email is already registered");
        }

        User user = new User(
                request.username().trim(),
                email,
                passwordEncoder.encode(request.password())
        );

        User savedUser = userRepository.save(user);
        return new AuthResponse(jwtService.generateToken(savedUser));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email().trim().toLowerCase())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        return new AuthResponse(jwtService.generateToken(user));
    }
}
