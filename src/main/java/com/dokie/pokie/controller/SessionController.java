package com.dokie.pokie.controller;

import com.dokie.pokie.constant.common.ApiRoutes;
import com.dokie.pokie.dto.common.ApiResponse;
import com.dokie.pokie.dto.session.JoinSessionRequestDTO;
import com.dokie.pokie.dto.session.SessionRequestDTO;
import com.dokie.pokie.dto.session.SessionResponseDTO;
import com.dokie.pokie.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.SESSIONS)
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SessionResponseDTO>>> getAllSessions() {
        List<SessionResponseDTO> sessions = sessionService.getAll();
        return ResponseEntity.ok(new ApiResponse<>(200, "Sessions fetched successfully", sessions));
    }

    @GetMapping(ApiRoutes.BY_ID)
    public ResponseEntity<ApiResponse<SessionResponseDTO>> getSessionById(@PathVariable Long id) {
        SessionResponseDTO session = sessionService.getById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Session fetched successfully", session));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SessionResponseDTO>> createSession(@RequestBody SessionRequestDTO dto) {
        SessionResponseDTO created = sessionService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Session created successfully", created));
    }

    @PostMapping(ApiRoutes.JOIN_SESSIONS)
    public ResponseEntity<ApiResponse<Void>> joinSession(@RequestBody JoinSessionRequestDTO dto) {
        sessionService.joinSession(dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "User joined the session successfully", null));
    }

    @DeleteMapping(ApiRoutes.BY_ID)
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        sessionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
