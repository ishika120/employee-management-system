package com.example.ordermanagement.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class OrderRequestDto {
    
	@NotBlank(message = "Product name is required")
	@Size(max = 100, message = "Product name must not exceed 100 characters")
    private String productName;
		
	@NotNull(message = "Quantity is required")
	@Min(value = 1, message = "Quantity must be at least 1")	
	private Integer quantity;
	
	@NotNull(message = "Total price is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Total price must be greater than 0")
	private BigDecimal totalPrice;
	
	@NotNull(message = "Order date is required")
	private LocalDateTime orderDate;
	
	private String customerName;
	
	private String orderStatus;
	
	
	
	
}
