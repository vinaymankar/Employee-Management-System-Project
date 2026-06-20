package com.technohertz.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sun.istack.NotNull;

import lombok.Data;

@Data
@Entity(name = "Employee_Details")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonProperty("id")
	@Column(name = "Employee_Id")
	private long EmpId;
	
	@JsonProperty("name")
	@Column(name = "Employee_Name")
	private String EmpName;
	
	@NotBlank(message = "EMAIL IS INVALID!")
	@JsonProperty("email")
	@Column(name = "Employee_Email", length = 100, unique = true)
	private String email;
	
	@JsonProperty("department")
	@Column(name = "Employee_Department")
	private String EmployeeDepartment;
	
	@Positive(message = "SALARY IS INVALID!")
	@JsonProperty("salary")
	@Column(name = "Employee_Salary")
	private double EmployeeSalary;
}
