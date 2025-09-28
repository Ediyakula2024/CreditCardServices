package com.example.CreditCard_Application.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class CreditCard {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private Long userid;
	private String cardType;
	private String status;
	private LocalDate appliedDate;
	public CreditCard(Long id, Long userid, String cardType, String status, LocalDate appliedDate) {
		super();
		this.id = id;
		this.userid = userid;
		this.cardType = cardType;
		this.status = status;
		this.appliedDate = appliedDate;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserid() {
		return userid;
	}
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDate getAppliedDate() {
		return appliedDate;
	}
	public void setAppliedDate(LocalDate appliedDate) {
		this.appliedDate = appliedDate;
	}
	public CreditCard() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
