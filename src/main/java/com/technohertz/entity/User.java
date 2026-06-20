package com.technohertz.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sun.istack.NotNull;

import lombok.Data;

@Data
@Entity(name = "User_Details")
public class User {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@JsonProperty("uid")
		@Column(name = "User_Id")
		private long UserId;
		
		@NotBlank(message = "USERNAME IS INVALID!")
		@JsonProperty("username")
		@Column(name = "User_Name",unique = true,length = 100)
		private String UserName;
		
		@NotBlank(message = "PASSWORD IS INVALID!")
		@JsonProperty("password")
		@Column(name = "User_Password", columnDefinition = "")
		private String UserPassword;
		
		@JsonProperty("role")
		@Column(name = "User_Role")
		private String Role;
		
	
}
