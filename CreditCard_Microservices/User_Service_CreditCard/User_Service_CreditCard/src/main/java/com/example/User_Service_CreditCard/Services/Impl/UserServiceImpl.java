package com.example.User_Service_CreditCard.Services.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.User_Service_CreditCard.Dto.LoginDto;
import com.example.User_Service_CreditCard.Dto.UserDto;
import com.example.User_Service_CreditCard.Entity.UserDeatils;
import com.example.User_Service_CreditCard.Repo.UserRepo;
import com.example.User_Service_CreditCard.SecurityConfig.JwtUtil;
import com.example.User_Service_CreditCard.Services.UserServices;

@Service
public class UserServiceImpl implements UserServices {

    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder coder;

    @Autowired
    private JwtUtil util;

    @Override
    public UserDto userRegister(UserDeatils user) {
        String pass = coder.encode(user.getPassword());
        String roles = "USER"; // default role
        UserDeatils s = new UserDeatils(user.getId(), user.getFirstname(), user.getLastname(), pass,
                user.getEmail(), user.getPan(), user.getSalary(), roles);
        repo.save(s);
        return new UserDto(user.getId(), user.getFirstname(), user.getLastname(), pass, user.getEmail(),
                user.getPan(), user.getSalary(), roles);
    }

    @Override
    public String userLogin(LoginDto dto) {
        UserDeatils user = repo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        if (coder.matches(dto.getPassword(), user.getPassword())) {
            // Generate JWT with roles
            String token = util.generateToken(user.getEmail(), user.getRole());
            System.out.println("Generated JWT: " + token);
            return token;
        } else {
            throw new RuntimeException("Invalid Credentials");
        }
    }

    @Override
    public UserDto getUserById(Long id) {
        UserDeatils user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        return new UserDto(user.getId(), user.getFirstname(), user.getLastname(),
                null, user.getEmail(), user.getPan(), user.getSalary(), user.getRole());
    }
}
