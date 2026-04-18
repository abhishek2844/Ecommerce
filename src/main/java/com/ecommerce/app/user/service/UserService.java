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
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Slf4j
@Service
public class UserService {


    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);


    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }



    public UserResponseDTO register(UserRequestDTO request){

        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            throw new ResourceAlreadyExistsException("Email already exists");
        });


        //Converting DTO --> Entity
        User user = UserMapper.toEntity(request);

            // Encrypt password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.USER);

        //Save to DB
        User savedUser = userRepository.save(user);

        //Converting Entity --> DTO
        return UserMapper.toDto(savedUser);

    }

    public LoginResponseDTO login(LoginRequestDTO request){

  /*      User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid Email or Password"));*/

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));


        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid Password");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole());

        return new LoginResponseDTO(user.getEmail(), "Login Successful", token);

       /* return LoginResponseDTO.builder()
               .message("Login Successful")
                .email(user.getEmail())
                .token(token)
                .build();*/

    }
}
