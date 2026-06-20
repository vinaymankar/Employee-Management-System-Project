package com.technohertz.service;

import java.util.List;

import com.technohertz.dto.EmployeeDto;
import com.technohertz.entity.Employee;

public interface EmployeeService {

	EmployeeDto getEmployeeByid(long id);

	EmployeeDto updateEmployeeById(long id, Employee employee);

	List<EmployeeDto> getAllEmployees(int page, int size);

	String deleteEmployeeById(long id);

	String createEmployee(Employee employee);

}
