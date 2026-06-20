package com.technohertz.controller;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.technohertz.apiresponse.ApiResponse;
import com.technohertz.dto.EmployeeDto;
import com.technohertz.entity.Employee;
import com.technohertz.service.EmployeeService;
@RequestMapping("/ems")
@RestController
public class HomeController {
	
	@Autowired
	private EmployeeService service;
	
	@GetMapping("/employees/{id}")
	public ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@PathVariable("id") long id){
		
		return new ResponseEntity<ApiResponse<EmployeeDto>>(
				new ApiResponse<EmployeeDto>(
						"EMPLOYEE FETCH SUCCSESFULLY!",
						HttpStatus.OK.value(),
						service.getEmployeeByid(id)
						), 
				HttpStatus.OK);
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<ApiResponse<EmployeeDto>> updateEmployeeById(@PathVariable("id") long id,
																		@RequestBody Employee employee){
		
		return new ResponseEntity<ApiResponse<EmployeeDto>>(
				new ApiResponse<EmployeeDto>(
						"EMPLOYEE UPDATED SUCCESFULLY!",
						HttpStatus.ACCEPTED.value(),
						service.updateEmployeeById(id,employee)
						), 
				HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/employees")
	public ResponseEntity<ApiResponse<List<EmployeeDto>>> getAllEmployees(
			@RequestParam int page,
	        @RequestParam int size){
		
		return new ResponseEntity<ApiResponse<List<EmployeeDto>>>(
				new ApiResponse<List<EmployeeDto>>(
						"ALL EMPLOYEES FETCH SUCCESFULLY!",
						HttpStatus.FOUND.value(),
						service.getAllEmployees(page, size)
						), 
				HttpStatus.FOUND);
	}
	
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<ApiResponse<String>> deleteEmployeeById(@PathVariable("id") long id){
		
		return new ResponseEntity<ApiResponse<String>>(
				new ApiResponse<String>(
						"EMPLOYEE DELETED SUCCESFULLY!",
						HttpStatus.MOVED_PERMANENTLY.value(),
						service.deleteEmployeeById(id)	
						), 
				HttpStatus.MOVED_PERMANENTLY);
	}
	
	@PostMapping("/employees")
	public ResponseEntity<ApiResponse<String>> createEmployee(@Valid @RequestBody Employee employee){
		
		return new ResponseEntity<ApiResponse<String>>(
				new ApiResponse<String>(
						"EMPLOYEE CREATED SUCCESFULLY!",
						HttpStatus.CREATED.value(),
						service.createEmployee(employee)	
						), 
				HttpStatus.CREATED);
	}
}
