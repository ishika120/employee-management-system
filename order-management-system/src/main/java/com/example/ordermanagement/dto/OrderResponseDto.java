package com.example.ordermanagement.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDto {
      
	private long id;
	
	private String productName;
	
	private Integer quantity;
	
	private BigDecimal totalPrice;
	
	private LocalDateTime orderDate;
	
	private String customerName;
	
	private String orderStatus;
	
	
	
	
}
