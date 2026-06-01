package com.example.employeemanagement.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.employeemanagement.dto.EmployeePatchDto;
import com.example.employeemanagement.dto.EmployeeRequestDto;
import com.example.employeemanagement.dto.EmployeeResponseDto;
import com.example.employeemanagement.dto.OrderDto;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exception.DuplicateResourceException;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.mapper.EmployeeMapper;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {
	
	   
       private final EmployeeRepository employeeRepository;
       
       private final RestTemplate restTemplate;
       
       
       //gett all employees
       @Override
       public List<EmployeeResponseDto> getAllEmployees() {
		   //fetch all employees from database
		   //convert to response dto
		   //return list of response dto
    	   
    	  return employeeRepository.findAll().stream()
				  .map(EmployeeMapper::toDto)
				  .collect(Collectors.toList());
	   }
       
       //Get Employee By id 
       @Override
       public EmployeeResponseDto getEmployeeById(Long id) {
    	   		   //fetch employee by id from database
    	   		   //if not found throw exception
    	   		   //convert to response dto
    	   		   //return response dto
    	   
    	   log.info("Calling Order Service API ");
    	   
    	   String url = "http://localhost:8081/api/orders";
    	   
    	   OrderDto[] orders = restTemplate.getForObject(url, 
    			   OrderDto[].class
    			   );
    	   
    	   log.info("Orders fetched successfully: {}", orders.length);
    	   
    	   Employee employee = employeeRepository.findById(id)
    			   				   .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));
    	   
    	   return EmployeeMapper.toDto(employee);
    	   
       }
       //create employee
       
       @Override
       public EmployeeResponseDto createEmployee(EmployeeRequestDto dto) {
    	   
    	   //convert request dto to entity
		   //save entity to database
		   //convert saved entity to response dto
		   //return response dto
		   
		  if(employeeRepository.existsByEmail(dto.getEmail())) {
			  throw new DuplicateResourceException("Employee with email " + dto.getEmail() + " already exists");
       }
		  Employee employee = EmployeeMapper.toEntity(dto);
		  Employee savedEmployee = employeeRepository.save(employee);
		  
		  return EmployeeMapper.toDto(savedEmployee);
	   }
	   
	   
	   //update employee
	   
	   @Override
	   public EmployeeResponseDto updateEmployee(Long id, EmployeePatchDto dto) {
		   //fetch employee by id from database
		   //if not found throw exception
		   //update employee details with request dto
		   //save updated employee to database
		   //convert updated employee to response dto
		   //return response dto
		   
		   Employee employee = employeeRepository.findById(id)
				   .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));
		   
		   if(dto.getFirstName() != null) {
			   employee.setFirstName(dto.getFirstName());
		   }
		   
		   if(dto.getLastName() != null) {
			   employee.setLastName(dto.getLastName());
		   }
		   
		   if(dto.getEmail() != null) {
			   if(employeeRepository.existsByEmail(dto.getEmail())) {
				   throw new DuplicateResourceException("Employee with email " + dto.getEmail() + " already exists");
			   }
			   employee.setEmail(dto.getEmail());
		   }
		   
		   if(dto.getDepartment() != null) {
			   employee.setDepartment(dto.getDepartment());
		   }
		   
		   if(dto.getJoiningDate() != null) {
			   employee.setJoiningDate(dto.getJoiningDate());
		   }
		   
		   Employee updatedEmployee = employeeRepository.save(employee);
		   
		   return EmployeeMapper.toDto(updatedEmployee);
	   }
	   
	   
	   //delete employee
	   
	   @Override
	   public void deleteEmployee(Long id) {
		   //fetch employee by id from database
		   //if not found throw exception
		   //delete employee from database
		   
		   Employee employee = employeeRepository.findById(id)
				   .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));
		   
		   employeeRepository.delete(employee);
	   }
	   
}
