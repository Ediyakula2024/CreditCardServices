package com.example.CreditCard_Application.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CreditCard_Application.Entity.CreditCard;

public interface CreditRepo extends JpaRepository<CreditCard,Long>{

}
