package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateStudentRequestDTO {
	
	@NotBlank(message="Name cannot be null/Empty or blank")
	@Size(min=2,max=50,message="student name must be within 2 to 50 character long")
	private String name;
	
	@NotNull
	@Min(value=18, message="Age must be 18 years old")
	private int age;
	
	@NotNull
	private int rollNo;
	@NotBlank(message ="Email cannot be blamk")
	@Email(message="Email should be valid")
	private String email;
	
	@NotEmpty
	private String subject;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	
}
