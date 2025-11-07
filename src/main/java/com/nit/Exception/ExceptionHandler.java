package com.nit.Exception;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.nit.model.ErrorMessage;
import com.nit.utility.Constant;

@ControllerAdvice
public class ExceptionHandler {

	@org.springframework.web.bind.annotation.ExceptionHandler(CustomerIdNotFoundException.class)
	public ResponseEntity<Object>CustomerHandlerException(CustomerIdNotFoundException exception){
		List<String> list= new ArrayList();
		list.add("Error message: Customer id not found");
		list.add("Error Details:"+exception.getLocalizedMessage());
		list.add("Error time:"+System.currentTimeMillis());
		ErrorMessage error= new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constant.Failed,"Customer id not found",list);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	
	@org.springframework.web.bind.annotation.ExceptionHandler(BookIdNotFoundException.class)
	public ResponseEntity<Object>CustomerHandlerException(BookIdNotFoundException exception){
		List<String> list= new ArrayList();
		list.add("Error message: book id not found");
		list.add("Error Details:"+exception.getLocalizedMessage());
		list.add("Error time:"+System.currentTimeMillis());
		ErrorMessage error= new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constant.Failed,"Book id not found",list);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	
	@org.springframework.web.bind.annotation.ExceptionHandler(CartIdNotfoundException.class)
	public ResponseEntity<Object>CustomerHandlerException(CartIdNotfoundException exception){
		List<String> list= new ArrayList();
		list.add("Error message: Cartitems are not found");
		list.add("Error Details:"+exception.getLocalizedMessage());
		list.add("Error time:"+System.currentTimeMillis());
		ErrorMessage error= new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constant.Failed,"Cartitems are not found",list);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	
	@org.springframework.web.bind.annotation.ExceptionHandler(InvalidCredentialException.class)
	public ResponseEntity<Object>CustomerHandlerException(InvalidCredentialException exception){
		List<String> list= new ArrayList();
		list.add("Error message: Invalid credentials");
		list.add("Error Details:"+exception.getLocalizedMessage());
		list.add("Error time:"+System.currentTimeMillis());
		ErrorMessage error= new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constant.Failed,"Invalid Credentials",list);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
}
