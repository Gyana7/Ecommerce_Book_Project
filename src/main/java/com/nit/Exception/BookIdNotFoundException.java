package com.nit.Exception;

public class BookIdNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public BookIdNotFoundException(String message) {
		super(message);
	}
}
