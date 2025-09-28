package com.example.User_Service_CreditCard.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.User_Service_CreditCard.Entity.UserDeatils;

public interface UserRepo extends JpaRepository<UserDeatils,Long>{
	Optional<UserDeatils> findByEmail(String email);

}
