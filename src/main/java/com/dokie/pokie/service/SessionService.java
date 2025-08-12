package com.dokie.pokie.service;

import com.dokie.pokie.dto.session.JoinSessionRequestDTO;
import com.dokie.pokie.dto.session.SessionRequestDTO;
import com.dokie.pokie.dto.session.SessionResponseDTO;
import com.dokie.pokie.dto.user.UserResponseDTO;
import com.dokie.pokie.exception.session.SessionNotFoundException;
import com.dokie.pokie.exception.user.UserNotFoundException;
import com.dokie.pokie.model.Session;
import com.dokie.pokie.model.User;
import com.dokie.pokie.repository.SessionRepository;
import com.dokie.pokie.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;

    public List<SessionResponseDTO> getAll() {
        return sessionRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SessionResponseDTO getById(Long id) {
        Session session = sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session with ID " + id + " not found"));
        return toDTO(session);
    }

    public SessionResponseDTO create(SessionRequestDTO dto) {
        User owner = userRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new UserNotFoundException("User with ID " + dto.getOwnerId() + " not found"));

        Session session = new Session();
        session.setName(dto.getName());
        session.setOwner(owner);
        session.setActive(true);

        Session saved = sessionRepository.save(session);
        return toDTO(saved);
    }

    public void delete(Long id) {
        if (!sessionRepository.existsById(id)) {
            throw new RuntimeException("Session with ID " + id + " not found");
        }
        sessionRepository.deleteById(id);
    }

    private SessionResponseDTO toDTO(Session session) {
        UserResponseDTO ownerDTO = new UserResponseDTO(
                session.getOwner().getId(),
                session.getOwner().getEmail(),
                session.getOwner().getFullName());

        return new SessionResponseDTO(
                session.getId(),
                session.getName(),
                session.isActive(),
                session.getCreatedAt(),
                session.getUpdatedAt(),
                ownerDTO);
    }

    @Transactional
    public void joinSession(JoinSessionRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new UserNotFoundException("User with ID " + dto.getUserId() + " not found"));

        Session session = sessionRepository.findById(dto.getSessionId())
                .orElseThrow(() -> new SessionNotFoundException("Session with ID " + dto.getSessionId() + " not found."));

        if (session.getUsers().contains(user)) {
            throw new IllegalStateException("User is already in the session.");
        }
    }
}
