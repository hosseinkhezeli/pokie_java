package com.dokie.pokie.service;

import com.dokie.pokie.dto.user.UserResponseDTO;
import com.dokie.pokie.exception.user.UserNotFoundException;
import com.dokie.pokie.model.User;
import com.dokie.pokie.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User with ID " + id + " not found");
        }
        userRepository.deleteById(id);
    }

    public UserResponseDTO getById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User with ID " + id + " not found"));
        return toDTO(user);

    }

    private UserResponseDTO toDTO(User user) {
        return new UserResponseDTO(user.getId(), user.getEmail(), user.getFullName());
    }
}
