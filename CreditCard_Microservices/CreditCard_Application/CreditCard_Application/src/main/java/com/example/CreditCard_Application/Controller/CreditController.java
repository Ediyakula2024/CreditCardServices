package com.example.CreditCard_Application.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CreditCard_Application.Dto.CreditCardRequestDto;
import com.example.CreditCard_Application.Services.Impl.CreditCardImpl;
@RestController
@RequestMapping("creditcard")
public class CreditController {
	@Autowired
	private CreditCardImpl impl;
	@PostMapping("/apply")
	public ResponseEntity<String> applyCreditCard(@RequestBody CreditCardRequestDto request,
	                                              @RequestHeader("Authorization") String authHeader) {
	    String token = authHeader.substring(7); // remove "Bearer " prefix
	    String eligible = impl.applyCreditCard(request, token);
	    return ResponseEntity.ok(eligible);
	}

	
	

}
