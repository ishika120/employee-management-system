package com.example.employeemanagement.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.example.employeemanagement.dto.EmployeePatchDto;
import com.example.employeemanagement.dto.EmployeeRequestDto;
import com.example.employeemanagement.dto.EmployeeResponseDto;

public interface EmployeeService {
	
             List<EmployeeResponseDto> getAllEmployees();
             
             EmployeeResponseDto createEmployee(EmployeeRequestDto dto);
             
             EmployeeResponseDto updateEmployee(Long id, EmployeePatchDto dto);
             
             void deleteEmployee(Long id);

	
			EmployeeResponseDto  getEmployeeById(Long id);
             
}
