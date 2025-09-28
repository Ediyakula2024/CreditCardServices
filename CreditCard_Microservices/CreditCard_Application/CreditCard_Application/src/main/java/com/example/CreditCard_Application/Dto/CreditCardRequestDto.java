package com.example.CreditCard_Application.Dto;

public class CreditCardRequestDto {
	private long userid;
	private String cardType;
	public CreditCardRequestDto(long userid, String cardType) {
		super();
		this.userid = userid;
		this.cardType = cardType;
	}
	public long getUserid() {
		return userid;
	}
	public void setUserid(long userid) {
		this.userid = userid;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public CreditCardRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
