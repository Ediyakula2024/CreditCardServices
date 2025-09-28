package com.example.User_Service_CreditCard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class UserServiceCreditCardApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceCreditCardApplication.class, args);
		System.out.println("Please let me know if you can facing any issues");
	
	   PasswordEncoder s=new BCryptPasswordEncoder();
	   String m="maysix";
	   String r=s.encode(m);
	   System.out.println(r);
	}
}
