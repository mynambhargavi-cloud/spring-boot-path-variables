package com.restapi.pathvariables.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restapi.pathvariables.entity.UsersInformation;

public interface UserRepository extends JpaRepository<UsersInformation, String> {
	 boolean existsByEmailId(String emailId);
	 List<UsersInformation> findByCity(String city);
	 List<UsersInformation> findByCityAndCountry(String city, String country);

}