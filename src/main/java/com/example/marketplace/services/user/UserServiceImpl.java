package com.example.marketplace.services.user;

import com.example.marketplace.dto.user.UserDtoRequest;
import com.example.marketplace.dto.user.UserDtoResponse;
import com.example.marketplace.entities.User;
import com.example.marketplace.mapper.UserMapper;
import com.example.marketplace.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private  UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository,UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper=userMapper;
    }

    @Override
    public UserDtoResponse createUser(UserDtoRequest userDtoRequest) {
        User user=userMapper.toEntity(userDtoRequest);
        User userSaved=userRepository.save(user);
        return userMapper.toDto(userSaved);
    }

    @Override
    public UserDtoResponse updateUser(Long id, UserDtoRequest userDtoRequest) {
        return null;
    }

    @Override
    public void deleteUser(Long id) {

    }

    @Override
    public UserDtoResponse getUserById(Long id) {
        return null;
    }

    @Override
    public List<UserDtoResponse> getAllUsers() {
        return null;
    }
}
