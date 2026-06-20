package com.technohertz.globalexception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.technohertz.apiresponse.ApiResponse;
import com.technohertz.exception.InvalidInputException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(InvalidInputException.class)
	public ResponseEntity<ApiResponse<?>> InvalidInputExceptionHandler(InvalidInputException ex){
		return new ResponseEntity<ApiResponse<?>>(
				new ApiResponse<String>(
						"INVALID CREDENTIALS!",
						HttpStatus.BAD_REQUEST.value(),
						ex.getMessage()
						),
				HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiResponse<?>> RuntimeExceptionHandler(RuntimeException ex){
		return new ResponseEntity<ApiResponse<?>>(
				new ApiResponse<String>(
						"RUNTIMEEXCEPTION FOUND!",
						HttpStatus.BAD_REQUEST.value(),
						ex.getMessage()
						),
				HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<?>> ExceptionHandler(Exception ex){
		return new ResponseEntity<ApiResponse<?>>(
				new ApiResponse<String>(
						"EXCEPTION FOUND!",
						HttpStatus.BAD_REQUEST.value(),
						ex.getMessage()
						),
				HttpStatus.BAD_REQUEST);
	}
	
}
