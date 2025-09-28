package com.example.CreditCard_Application.Services.Impl;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.CreditCard_Application.CreditCardApplication;
import com.example.CreditCard_Application.Dto.CreditCardRequestDto;
import com.example.CreditCard_Application.Dto.UserDto;
import com.example.CreditCard_Application.Entity.CreditCard;
import com.example.CreditCard_Application.Repo.CreditRepo;
import com.example.CreditCard_Application.Services.CreditCardService;

@Service
public class CreditCardImpl implements CreditCardService{
	@Autowired
	private CreditRepo repo;
	@Autowired
	private WebClient.Builder webClientBuilder;

	@Override
	public String applyCreditCard(CreditCardRequestDto request,String token) {
		 UserDto user = webClientBuilder.build()
			        .get()
			        .uri("http://localhost:8083/api/" + request.getUserid())
			        .header("Authorization", "Bearer " + token) // forward the JWT
			        .retrieve()
			        .bodyToMono(UserDto.class)
			        .block();

			    // check eligibility
			    String eligible = "INELIGIBLE";
			    if(request.getCardType().equals("PLATINUM") && user.getSalary() >= 100000) {
			        eligible = "ELIGIBLE";
			    } else if(request.getCardType().equals("GOLD") && user.getSalary() >= 40000) {
			        eligible = "ELIGIBLE";
			    }
			    CreditCard card = new CreditCard();
		        card.setUserid(request.getUserid());
		        card.setCardType(request.getCardType());
				card.setStatus(eligible);
		        card.setAppliedDate(LocalDate.now());
		        repo.save(card);
			    return eligible;
		
	}

}
