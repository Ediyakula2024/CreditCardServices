package com.example.CreditCard_Application.Services;

import org.springframework.stereotype.Service;

import com.example.CreditCard_Application.Dto.CreditCardRequestDto;

@Service
public interface CreditCardService {
	
	String applyCreditCard(CreditCardRequestDto request,String token);

}
