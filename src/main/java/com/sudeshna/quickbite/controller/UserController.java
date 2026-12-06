package com.sudeshna.quickbite.controller;
//import com.sudeshna.quickbite.service.UserService;

import com.sudeshna.quickbite.dto.LoginRequest;
import com.sudeshna.quickbite.dto.LoginResponse;
import com.sudeshna.quickbite.dto.RegisterResponse;
import com.sudeshna.quickbite.entity.User;
import com.sudeshna.quickbite.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;


    public UserController(UserService userService) {

        this.userService = userService;
    }


    // signup Use
    @PostMapping("/register")
    public RegisterResponse registerUser(@RequestBody User user){
        return userService.registerUser(user);
    }


    //LOGIN User
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest) {
        String token = userService.loginUser(loginRequest);//class.methhodname(pass the object)

        return ResponseEntity.ok(new LoginResponse(token));
    }

}
