package com.example.employeemanagement.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderDto {
        
	private Long id;
	
	private String productName;
	
	private Integer quantity;
	
    private BigDecimal totalPrice;
}
