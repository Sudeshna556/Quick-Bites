package com.sudeshna.quickbite.service;

import com.sudeshna.quickbite.dto.LoginRequest;
import com.sudeshna.quickbite.entity.User;
import com.sudeshna.quickbite.repository.UserRepository;
import com.sudeshna.quickbite.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.sudeshna.quickbite.dto.RegisterResponse;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    //register/signup
    public RegisterResponse registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        //if user stored then return the saved user email
        User storedUser = userRepository.save(user);
        //send the user response
        return new RegisterResponse(storedUser.getEmail());
    }

    //login method
    public String loginUser(LoginRequest loginRequest){

        //find the user by email
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        //check if the entered pw is matched with the stored pw
        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid password !!");
        }
        //if matched, add jwt token to the email during login
        String token = jwtService.generateToken(user.getEmail());

        return token; // return the token to the user.
    }

}