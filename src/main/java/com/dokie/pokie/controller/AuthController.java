package com.dokie.pokie.controller;

import com.dokie.pokie.constant.common.ApiRoutes;
import com.dokie.pokie.dto.auth.LoginRequestDTO;
import com.dokie.pokie.dto.auth.LoginResponseDTO;
import com.dokie.pokie.dto.auth.SignUpRequestDTO;
import com.dokie.pokie.dto.common.ApiResponse;
import com.dokie.pokie.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiRoutes.AUTH)
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping(ApiRoutes.LOGIN)
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@RequestBody LoginRequestDTO dto) {
        LoginResponseDTO response = authService.login(dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "Login successful", response));
    }

    @PostMapping(ApiRoutes.SIGNUP)
    public ResponseEntity<ApiResponse<Long>> signup(@RequestBody SignUpRequestDTO dto) {
        Long userId = authService.signup(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Signup successful", userId));
    }
}
