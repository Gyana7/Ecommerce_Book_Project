package com.nit.controller;

import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.dto.LoginDto;
import com.nit.dto.UserDto;
import com.nit.dto.UserRegisterDto;
import com.nit.entity.UserRegister;
import com.nit.model.ResponseMessage;
import com.nit.service.IuserService;
import com.nit.utility.Constant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "UserRegisterController Controller",description = "Register Create, read, update and delete")
public class UserController {
	
	@Autowired
	private IuserService service;
	
	
	
	@PostMapping("/register")
	
    @Operation(summary = "Post Customer",description = "create new Customer")
    @ApiResponses({
     @ApiResponse(responseCode = "201",description = "Employee created successfully"),
     @ApiResponse(responseCode = "400",description = "Badrequest"),
     @ApiResponse(responseCode = "500",description = "Internal server Error"),
     
 })
	public ResponseEntity<ResponseMessage> UserRegisterForm(@RequestBody UserRegisterDto registerdto) {
		try {
			if(registerdto.getEmail()==null ||registerdto.getEmail().isEmpty()||registerdto.getPassword()==null||registerdto.getPassword().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "Email or password can not be empty"));
			}
			UserRegister user= service.InsertUser(registerdto);
			
			if(registerdto != null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success, "Online Book register sucessfully", user));	
			}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "user register failed", user));
			}
			
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failed, "Internal server error"));
		}
		
		
		
		
		
		
		
	}
	
			// geting userdetails
	
			@GetMapping("/userDetails/{id}")
			@Operation(summary = "Get User Details", description = "Fetch user details by ID")
			@ApiResponses({
			    @ApiResponse(responseCode = "200", description = "User found successfully"),
			    @ApiResponse(responseCode = "404", description = "User not found"),
			    @ApiResponse(responseCode = "500", description = "Internal server error"),
			})
			public UserDto showuser(@PathVariable Integer id) {
				UserDto user = service.getUser(id);
				
				return user;
			}
			
			
			// Login user
			
			@PostMapping("/userlogin")
			@Operation(summary = "Checking user Login", description = "user login")
			@ApiResponses({
			    @ApiResponse(responseCode = "200", description = "User found successfully"),
			    @ApiResponse(responseCode = "401", description = "Unauthorized"),
			    @ApiResponse(responseCode = "500", description = "Internal server error"),
			})
			public ResponseEntity<ResponseMessage>userLogin(@RequestBody LoginDto userlogindto){
				try {
				if(userlogindto.getEmail()==null ||userlogindto.getEmail().isBlank() ||userlogindto.getPassword()==null||userlogindto.getPassword().isBlank() ) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "Email and password should not be empty"));
				}
				UserRegister register=service.checkUser(userlogindto);
				
				if(register != null) {
					
					if(register.getEmail().equalsIgnoreCase(userlogindto.getEmail()) && register.getPassword().equalsIgnoreCase(userlogindto.getPassword())) {
						return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK, Constant.Success, "Login sucessfull", register));
					}
				}
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ResponseMessage(HttpURLConnection.HTTP_UNAUTHORIZED, Constant.Failure, "Invalid Credential"));
				
				}catch(Exception e) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failure, "Internal server error"));
				}
			}
			
			
		// both upload file and new user

		@PostMapping(value = "/registeruploadfiles", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
		public ResponseEntity<ResponseMessage> Userregisteranduploadfile(@RequestParam String jsondata,
				@RequestParam MultipartFile[] files) {
			try {
				if (jsondata == null || jsondata.isBlank() || files == null || files.length == 0
						|| Arrays.stream(files).allMatch(MultipartFile::isEmpty)) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed,
									"user and files are should not be empty"));
				}
				UserRegisterDto userdto = new ObjectMapper().readValue(jsondata, UserRegisterDto.class);
				UserRegister userregister = service.uploadMultiuser(userdto, files);
				if (userregister != null) {
					return ResponseEntity.status(HttpStatus.CREATED)
							.body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success,
									"user and files are uploaded sucessfully", userregister));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "user and files are uploaded failed"));
			} catch (Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
						HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failed, "Internal Server error"));
			}

		}
		
		
		@GetMapping("/getallusers")
		@Operation(summary = "getting user details", description = "get all user")
//		@ApiResponses({
//		    @ApiResponse(responseCode = "200", description = "User found successfully"),
//		    @ApiResponse(responseCode = "400", description = "Unauthorized"),
//		    @ApiResponse(responseCode = "500", description = "Internal server error"),
//		})
		public List<UserRegister>showalluserDetails(){
			List<UserRegister> alluserlist = service.getAlluser();
			return alluserlist;
		}

}
