package com.nit.mongoEntity;


import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Column;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;

@Document(collection = "User_register")
@Data
public class UserRegistermongo {

	
	@jakarta.persistence.Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer Id;
	
	private String firstname;

	private String lastname;

	private String email;

	private String password;

	private Long mobileno;

}
