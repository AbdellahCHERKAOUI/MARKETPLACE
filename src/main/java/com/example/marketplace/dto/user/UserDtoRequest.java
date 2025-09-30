package com.example.marketplace.dto.user;
import com.example.marketplace.enums.Role;
import lombok.Data;

@Data
public class UserDtoRequest {
    private String firstName;
    private String lastName;
    private String email;
    private Long phoneNumber;
    private Role role;
    private String Password;
}
