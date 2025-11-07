package com.nit.model;

import java.util.List;

import lombok.Data;

@Data
public class ResponseMessage {

	private Integer statuscode;
	private String status;
	private String message;
	private Object data;
	private List<?> list;
	
	public ResponseMessage(Integer statuscode, String status, String message, Object data) {
		this.statuscode = statuscode;
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public ResponseMessage(Integer statuscode, String status, String message) {
		
		this.statuscode = statuscode;
		this.status = status;
		this.message = message;
	}

	public ResponseMessage(Integer statuscode, String status, String message, List<?> list) {
		
		this.statuscode = statuscode;
		this.status = status;
		this.message = message;
		this.list = list;
	}

	
	
	
}
