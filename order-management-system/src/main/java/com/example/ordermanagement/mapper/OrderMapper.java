package com.example.ordermanagement.mapper;

import org.springframework.stereotype.Component;

import com.example.ordermanagement.dto.OrderRequestDto;
import com.example.ordermanagement.dto.OrderResponseDto;
import com.example.ordermanagement.entity.Order;

@Component
public class OrderMapper {
       
	public Order toEntity(OrderRequestDto dto) {
		 return Order.builder()
		  .productName(dto.getProductName())
		  .quantity(dto.getQuantity())
		  .totalPrice(dto.getTotalPrice())
		  .orderDate(dto.getOrderDate())
		  .customerName(dto.getCustomerName())
		  .orderStatus(dto.getOrderStatus())
		  .build();
	}

	public OrderResponseDto toResponseDto(Order order) {
		return OrderResponseDto.builder()
				.id(order.getId())
				.productName(order.getProductName())
				.quantity(order.getQuantity())
				.totalPrice(order.getTotalPrice())
				.orderDate(order.getOrderDate())
				.customerName(order.getCustomerName())
				.orderStatus(order.getOrderStatus())
				.build();
	}
	
}
