package com.technohertz.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technohertz.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long>{
	
	
	
}
