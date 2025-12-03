package com.jsp.springboot.springboot_Actordb.exception;

public class UserNotFoundByIdException extends RuntimeException{
	
	public final String message;

	public UserNotFoundByIdException(String message) {
		super(message);
		this.message = message;
	}
	

}
