package com.project.fitness.Service;

import com.project.fitness.DTO.LoginRequest;
import com.project.fitness.DTO.RegisterRequest;
import com.project.fitness.DTO.UserResponse;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.model.USER;
import com.project.fitness.model.UserRole;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    // =========================
    // REGISTER
    // =========================
    public UserResponse register(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Create new user
        USER user = new USER();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        // Encrypt password before saving
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Default role
        user.setRole(UserRole.USER);

        // Save user
        USER savedUser = userRepository.save(user);

        // Return safe response without password
        return mapToResponse(savedUser);
    }


    // =========================
    // MAP USER TO RESPONSE
    // =========================
    public UserResponse mapToResponse(USER savedUser) {

        UserResponse response = new UserResponse();

        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setCreatedAT(savedUser.getCreateAT());
        response.setUpdatedAT(savedUser.getUpdateAT());

        return response;
    }


    // =========================
    // AUTHENTICATE / LOGIN
    // =========================
    public USER authenticate(LoginRequest loginRequest) {

        USER user = userRepository.findByEmail(
                loginRequest.getEmail()
        );

        // User doesn't exist
        if (user == null) {
            throw new BadCredentialsException("Invalid Credentials");
        }

        // Check password
        if (!passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword()
        )) {
            throw new BadCredentialsException("Invalid Credentials");
        }

        return user;
    }
}