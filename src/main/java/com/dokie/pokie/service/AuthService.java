package com.dokie.pokie.service;

import com.dokie.pokie.dto.auth.LoginRequestDTO;
import com.dokie.pokie.dto.auth.LoginResponseDTO;
import com.dokie.pokie.dto.auth.SignUpRequestDTO;
import com.dokie.pokie.model.User;
import com.dokie.pokie.repository.UserRepository;
import com.dokie.pokie.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponseDTO login(LoginRequestDTO dto) {
        // 1. Find user by email
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // 2. Check password
        if (!passwordEncoder.matches(dto.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }

        // 3. Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail());

        // 4. Return response DTO
        return new LoginResponseDTO(token, user.getEmail(), user.getFullName());
    }

    public Long signup(SignUpRequestDTO dto) {
        // 1. Check if email is already taken
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // 2. Create new user
        User newUser = new User();
        newUser.setEmail(dto.getEmail());
        newUser.setFullName(dto.getFullName());
        newUser.setPasswordHash(passwordEncoder.encode(dto.getPassword()));

        // 3. Save to DB
        User saved = userRepository.save(newUser);

        return saved.getId();
    }
}
