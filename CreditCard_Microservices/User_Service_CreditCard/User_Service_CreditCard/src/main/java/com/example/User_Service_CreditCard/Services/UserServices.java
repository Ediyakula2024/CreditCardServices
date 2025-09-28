package com.example.User_Service_CreditCard.Services;

import org.springframework.stereotype.Component;

import com.example.User_Service_CreditCard.Dto.LoginDto;
import com.example.User_Service_CreditCard.Dto.UserDto;
import com.example.User_Service_CreditCard.Entity.UserDeatils;
@Component
public interface UserServices {
	UserDto userRegister(UserDeatils user);
	public String userLogin(LoginDto dto);
	UserDto getUserById(Long id);
	

}
