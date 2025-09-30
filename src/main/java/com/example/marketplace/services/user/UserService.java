package com.example.marketplace.services.user;

import com.example.marketplace.dto.user.UserDtoRequest;
import com.example.marketplace.dto.user.UserDtoResponse;

import java.util.List;

public interface UserService {
    UserDtoResponse createUser(UserDtoRequest userDtoRequest);
    UserDtoResponse updateUser(Long id, UserDtoRequest userDtoRequest);
    void deleteUser(Long id);
    UserDtoResponse getUserById(Long id);
    List<UserDtoResponse> getAllUsers();
}
