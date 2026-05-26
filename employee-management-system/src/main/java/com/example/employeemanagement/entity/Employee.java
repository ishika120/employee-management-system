package com.example.employeemanagement.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Builder
public class Employee {
	   
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	  
	  private String firstName;
	  
	  private String lastName;
	  
	  private String email;
	  
	  private String department;
	  
	  private LocalDate joiningDate;
	  
	  

	  // Removed manual constructors and getters/setters because Lombok annotations generate them.

       
       
       
       
       
       
       
       
       
       @Override
       public String toString() {
            return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", joiningDate=" + joiningDate +
                '}';
       }

}