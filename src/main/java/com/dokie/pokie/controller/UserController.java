package com.dokie.pokie.controller;


import com.dokie.pokie.constant.common.ApiRoutes;
import com.dokie.pokie.dto.common.ApiResponse;
import com.dokie.pokie.dto.user.UserRequestDTO;
import com.dokie.pokie.dto.user.UserResponseDTO;
import com.dokie.pokie.exception.user.UserNotFoundException;
import com.dokie.pokie.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiRoutes.USERS)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @DeleteMapping(ApiRoutes.BY_ID)
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "User deleted successfully", null));
    }

    @GetMapping(ApiRoutes.BY_ID)
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUserById(@PathVariable Long id) {
        try {
            UserResponseDTO user = userService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "User fetched successfully", user));
        } catch (UserNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
