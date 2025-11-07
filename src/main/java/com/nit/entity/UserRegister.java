package com.nit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "Register")
@Data
@AllArgsConstructor
@NoArgsConstructor
//@RequiredArgsConstructor
public class UserRegister {

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@jakarta.persistence.Id
	@Column(name = "ID")
	private Integer Id;

	@Column(name = "firstname", length = 30)
	private String firstname;

	@Column(name = "lastname", length = 30)
	private String lastname;

	@Column(name = "email", length = 30)
	private String email;

	@Column(name = "password", length = 30)
	private String password;

	@Column(name = "mobileno")
	private Long mobileno;

}
