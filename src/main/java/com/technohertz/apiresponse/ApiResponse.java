package com.technohertz.apiresponse;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ApiResponse<T> {
	

	private String message;
	
	private int statuscode;
	
	private T data;
	
	private LocalDateTime timestamp= LocalDateTime.now();
	
	public ApiResponse(String message, int value, T data) {
		this.statuscode = value;
		this.message = message;
		this.data = data;
	} 
}
