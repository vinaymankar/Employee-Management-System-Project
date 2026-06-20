package com.technohertz.helper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.technohertz.dto.EmployeeDto;
import com.technohertz.entity.Employee;

@Component
public class DtoConverter {
	
	public EmployeeDto getEmployeeDto(Employee employee) {
		return new ModelMapper()
				.map(employee, EmployeeDto.class);
	}
}
