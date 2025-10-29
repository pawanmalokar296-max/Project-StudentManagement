package com.example.demo.UserServiceException;

import org.springframework.http.HttpStatus;

public class UserServiceException  extends RuntimeException{

	private String errorMessage;
	private HttpStatus httpStatus;

	public UserServiceException(String message) {

		super(message);
	}

	public UserServiceException(String errorMessage,HttpStatus httpStatus) {

		this.errorMessage = errorMessage;
		this.httpStatus = httpStatus;
	}

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return errorMessage;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
}
