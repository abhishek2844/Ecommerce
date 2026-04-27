package com.ecommerce.app.user.service;

import com.ecommerce.app.common.exception.InvalidCredentialsException;
import com.ecommerce.app.common.exception.ResourceAlreadyExistsException;
import com.ecommerce.app.config.JwtUtil;
import com.ecommerce.app.user.dto.LoginRequestDTO;
import com.ecommerce.app.user.dto.LoginResponseDTO;
import com.ecommerce.app.user.dto.UserRequestDTO;
import com.ecommerce.app.user.dto.UserResponseDTO;
import com.ecommerce.app.user.entity.Role;
import com.ecommerce.app.user.entity.User;
import com.ecommerce.app.user.mapper.UserMapper;
import com.ecommerce.app.user.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ================= REGISTER =================
    public UserResponseDTO register(UserRequestDTO request){

        log.info("Register request for email: {}", request.getEmail());

        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            log.warn("Registration failed - email already exists: {}", request.getEmail());
            throw new ResourceAlreadyExistsException("Email already exists");
        });

        User user = UserMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);

        log.info("User registered successfully with id: {}", savedUser.getId());

        return UserMapper.toDto(savedUser);
    }

    // ================= LOGIN =================
    public LoginResponseDTO login(LoginRequestDTO request){

        // ✅ log BEFORE DB call
        log.info("Login attempt for email: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    log.warn("Login failed - user not found: {}", request.getEmail());
                    return new InvalidCredentialsException("Invalid Email or Password");
                });

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            log.warn("Login failed - invalid password for email: {}", request.getEmail());
            throw new InvalidCredentialsException("Invalid Email or Password");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole()
        );

        log.info("Login successful for email: {}", user.getEmail());

        return new LoginResponseDTO(
                user.getEmail(),
                "Login Successful",
                token
        );
    }
}