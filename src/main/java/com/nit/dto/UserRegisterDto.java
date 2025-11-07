package com.nit.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRegisterDto {

	private String firstname;
	private String lastname;
	
	@NotBlank(message ="Email cannot blank")
	@Schema(description ="User email",example = "Enter email")
	private String email;
	@NotBlank(message = "Password cannot blank")
	@Schema(description ="User password",example = "Enter password")
	private String password;
	private Long mobileno;

}
