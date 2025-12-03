package com.jsp.springboot.springboot_Actordb.exception;

public class ActorNotFoundException extends RuntimeException {
	private final String message;

	public ActorNotFoundException(String message) {
		super(message);
		this.message=message;
		
		
	}
	

}
