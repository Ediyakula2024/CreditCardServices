package com.example.User_Service_CreditCard.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.User_Service_CreditCard.Dto.LoginDto;
import com.example.User_Service_CreditCard.Dto.UserDto;
import com.example.User_Service_CreditCard.Entity.UserDeatils;
import com.example.User_Service_CreditCard.Services.Impl.UserServiceImpl;

@RestController
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	private UserServiceImpl impl;
	@PostMapping("/register")
	ResponseEntity <UserDto> userRegister(@RequestBody UserDeatils user){
		UserDto use=impl.userRegister(user);
		return new ResponseEntity<>(use,HttpStatus.CREATED);
	}
	@PostMapping("/login")
	 String userLogin(@RequestBody LoginDto chec){
		String s=impl.userLogin(chec);
		return s;
	}
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
		UserDto userDto=impl.getUserById(id);
		return ResponseEntity.ok(userDto);
	}
	
	

}
