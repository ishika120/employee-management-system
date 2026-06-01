package com.example.employeemanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanagement.dto.EmployeePatchDto;
import com.example.employeemanagement.dto.EmployeeRequestDto;
import com.example.employeemanagement.dto.EmployeeResponseDto;
import com.example.employeemanagement.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	//Get All
	@GetMapping
	public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees() {
		
		return ResponseEntity.ok(employeeService.getAllEmployees());
	}
	
	//Get Employee by id
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
		
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}
	
	
	//Create 
	@PostMapping
	public ResponseEntity<EmployeeResponseDto> createEmployee(@Valid @RequestBody EmployeeRequestDto dto) {
		
		return new ResponseEntity<>(employeeService.createEmployee(dto), HttpStatus.CREATED);
		
	}
	
	//Patch update
	
	@PatchMapping("/{id}")
	public ResponseEntity<EmployeeResponseDto> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeePatchDto dto) {
		
		return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
	}
	
	//Delete
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
		
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}
	
	

}
