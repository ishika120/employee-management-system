package com.example.employeemanagement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeePatchDto {
	
	@Size(max = 50, message = "First name must be less than 50 characters")
	private String firstName;
	
	@Size(max = 50, message = "Last name must be less than 50 characters")
	private String lastName;
	
	@Email(message = "Email should be valid")
	private String email;
	
	private String department;
	
	@PastOrPresent(message = "Joining date cannot be in the future")
	private LocalDate joiningDate;

}
