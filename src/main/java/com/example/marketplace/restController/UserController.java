package com.example.marketplace.restController;

import com.example.marketplace.dto.user.UserDtoRequest;
import com.example.marketplace.dto.user.UserDtoResponse;
import com.example.marketplace.services.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("/createUser")
    public ResponseEntity<UserDtoResponse> createUser(@RequestBody UserDtoRequest userDtoRequest){
        UserDtoResponse userDtoResponse=userService.createUser(userDtoRequest);
        return ResponseEntity.ok(userDtoResponse);
    }
}
