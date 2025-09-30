package com.example.marketplace.dto.user;

import com.example.marketplace.enums.Role;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class UserDtoResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Long phoneNumber;
    private String Password;
    private Role role;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
}
