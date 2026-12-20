package com.example.backend.service;


import com.example.backend.dto.request.UserRegisterRequestDTO;
import com.example.backend.dto.response.UserResponseDTO;
import com.example.backend.entity.Users;
import com.example.backend.exception.EmailAlreadyExistException;
import com.example.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO registerUser(
            UserRegisterRequestDTO requestDTO) {

        if (userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new EmailAlreadyExistException(
                    "Email already exists"
            );
        }

        Users user = new Users();

        user.setUserName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());

        user.setPasswordHash(
                passwordEncoder.encode(requestDTO.getPassword())
        );

        Users savedUser = userRepository.save(user);

        UserResponseDTO responseDTO = new UserResponseDTO();

        responseDTO.setName(savedUser.getUserName());
        responseDTO.setName(savedUser.getUserName());
        responseDTO.setEmail(savedUser.getEmail());

        return responseDTO;
    }
}
