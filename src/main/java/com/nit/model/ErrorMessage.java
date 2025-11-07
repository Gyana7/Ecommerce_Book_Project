package com.nit.model;

import java.util.List;

import lombok.Data;

@Data
public class ErrorMessage {

	private Integer statuscode;
	private String status;
	private String message;
	
	private List<String> Details;

	public ErrorMessage(Integer statuscode, String status, String message) {
		super();
		this.statuscode = statuscode;
		this.status = status;
		this.message = message;
	}

	
	public ErrorMessage(Integer statuscode, String status, String message, List<String> Details) {
		
		this.statuscode = statuscode;
		this.status = status;
		this.message = message;
		this.Details = Details;
	}
	
}
