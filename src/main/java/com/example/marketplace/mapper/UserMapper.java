package com.example.marketplace.mapper;

import com.example.marketplace.dto.user.UserDtoRequest;
import com.example.marketplace.dto.user.UserDtoResponse;
import com.example.marketplace.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserDtoRequest dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        user.setCreated_at(java.time.LocalDateTime.now());
        user.setUpdated_at(java.time.LocalDateTime.now());
        return user;
    }

    public UserDtoResponse toDto(User user) {
        UserDtoResponse dto = new UserDtoResponse();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setRole(user.getRole());
        dto.setCreated_at(user.getCreated_at());
        dto.setCreated_at(user.getUpdated_at());
        return dto;
    }
}
