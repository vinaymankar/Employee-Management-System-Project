package com.technohertz.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.technohertz.dao.EmployeeRepo;
import com.technohertz.dto.EmployeeDto;
import com.technohertz.entity.Employee;
import com.technohertz.exception.InvalidInputException;
import com.technohertz.helper.DtoConverter;
import com.technohertz.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepo REPOSERVICE;
	
	@Autowired
	public DtoConverter EmpDto;
	
	@Override
	public EmployeeDto getEmployeeByid(long id) {
		Employee employee=null;
			if(REPOSERVICE.existsById(id)) {
				employee=REPOSERVICE.findById(id).get();
			}else {
				throw new InvalidInputException("PLEASE INTER VALID ID!");
				}
		return EmpDto.getEmployeeDto(employee);
	}

	@Override
	public EmployeeDto updateEmployeeById(long id, Employee employee) {
		Employee tempEmployee=REPOSERVICE.findById(id).get();
		if(REPOSERVICE.existsById(id)) {
		if(employee!=null) {
			if(employee.getEmpName()!=null){
				tempEmployee.setEmpName(employee.getEmpName());
			}
			if(employee.getEmail()!=null){
				tempEmployee.setEmail(employee.getEmail());
			}

			if(employee.getEmployeeDepartment()!=null){
				tempEmployee.setEmployeeDepartment(employee.getEmployeeDepartment());
			}
			if(employee.getEmployeeSalary()!=0){
				tempEmployee.setEmployeeSalary(employee.getEmployeeSalary());
			}
		}else {
			throw new InvalidInputException("PLEASE PROVIDE EMPLOYEE DETAILS");
			}
		}else {
			throw new InvalidInputException("PLEASE INTER VALID ID!");
			}
		
		return EmpDto.getEmployeeDto(REPOSERVICE.save(tempEmployee));
	}

	@Override
	public List<EmployeeDto> getAllEmployees(int page, int size) {

	    Pageable pageable = PageRequest.of(page, size);

	    Page<Employee> employeePage = REPOSERVICE.findAll(pageable);

	    List<EmployeeDto> listOfEmployeeDto = new ArrayList<>();

	    for(Employee emp : employeePage.getContent()) {
	        listOfEmployeeDto.add(EmpDto.getEmployeeDto(emp));
	    }

	    return listOfEmployeeDto;
	}

	@Override
	public String deleteEmployeeById(long id) {
		if(REPOSERVICE.existsById(id)) {
		REPOSERVICE.deleteById(id);
		}else {
			throw new InvalidInputException("PLEASE INTER VALID ID!");
			}
		return id+" IS DELETED PERMANENTLY!";
	}

	@Override
	public String createEmployee(Employee employee) {
		if(employee!=null) {
			
				REPOSERVICE.save(employee);
			
		}else {
			throw new InvalidInputException("PLEASE PROVIDE EMPLOYEE DETAILS");
			}
		return employee+" EMPLOYEE SAVED SUCCESFULLY!";
	}
	

}
