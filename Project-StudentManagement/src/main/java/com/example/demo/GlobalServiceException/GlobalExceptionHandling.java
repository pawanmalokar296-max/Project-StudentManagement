package com.example.demo.GlobalServiceException;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.UserServiceException.UserServiceException;


@Component
@ControllerAdvice
public class GlobalExceptionHandling {
  
	 @ExceptionHandler
	 public ResponseEntity globalExceptionHandling(UserServiceException e){

    	 return  new ResponseEntity(e.getMessage(),e.getHttpStatus());
    	 
     } 
	 
	
}
