package com.example.employeemanagement.mapper;

import com.example.employeemanagement.dto.EmployeeRequestDto;
import com.example.employeemanagement.dto.EmployeeResponseDto;
import com.example.employeemanagement.entity.Employee;

public class EmployeeMapper {
           
	public static Employee toEntity(EmployeeRequestDto dto) {
		
		return Employee.builder()
				.firstName(dto.getFirstName())
				.lastName(dto.getLastName())
				.email(dto.getEmail())
				.department(dto.getDepartment())
				.joiningDate(dto.getJoiningDate())
				.build();
		
		
	}
	
	public static EmployeeResponseDto toDto(Employee employee) {
		return EmployeeResponseDto.builder()
				.id(employee.getId())
				.firstName(employee.getFirstName())
				.lastName(employee.getLastName())
				.email(employee.getEmail())
				.department(employee.getDepartment())
				.joiningDate(employee.getJoiningDate())
				.build();
				
	}
	    
}