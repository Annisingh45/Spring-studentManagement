package com.jsp.springboot.springboot_Actordb.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jsp.springboot.springboot_Actordb.exception.ActorNotFoundException;
import com.jsp.springboot.springboot_Actordb.exception.UserNotFoundByIdException;
import com.jsp.springboot.springboot_Actordb.utility.ErrorStructure;

@RestControllerAdvice
public class ApplicationExceptionHandler {
	
	@ExceptionHandler
	public ErrorStructure handleUserNotFoundById(UserNotFoundByIdException ex)
	{
		//1st approach by using static method present in map interface
//		return Map.of("status",404,
//				     "message",  ex.getMessage(),
//				     "rootcause", "user not found by the given id"
//				);
		//2nd way
//		Map<String,Object> response=new HashMap<String, Object>();
//		response.put("status",404);
//		response.put ("message",  ex.getMessage());
//		response.put( "rootcause", "user not found by the given id");
//		return response;
		return ErrorStructure.create(404, ex.getMessage(), "Äctor not found by this given Id" );
	}
	@ExceptionHandler
	public ErrorStructure handleActorNotFound(ActorNotFoundException ex)
	{
		return  ErrorStructure.create(HttpStatus.NOT_FOUND.value(), ex.getMessage(), "Äctor not found" );
	}
	
	
	

}
