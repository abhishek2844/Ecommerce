package com.ecommerce.app.user.mapper;

import com.ecommerce.app.user.dto.UserRequestDTO;
import com.ecommerce.app.user.dto.UserResponseDTO;
import com.ecommerce.app.user.entity.User;

public class UserMapper {

    //converting Request DTO --> Entity
    public static User toEntity(UserRequestDTO dto){
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }

    //Converting Entity to Response DTO
    public static UserResponseDTO toDto(User user){
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
