package com.example.backend.controller;

import com.example.backend.dto.request.UserRegisterRequestDTO;
import com.example.backend.dto.response.ApiResponseDTO;
import com.example.backend.dto.response.UserResponseDTO;
import com.example.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> registerUser(
            @Valid @RequestBody UserRegisterRequestDTO requestDTO) {

        UserResponseDTO response =
                userService.registerUser(requestDTO);


        ApiResponseDTO<UserResponseDTO> apiResponse=new ApiResponseDTO<>(true,"User register successfully!",
                response);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(apiResponse);
    }
}
