package com.example.ordermanagement.service;

import java.util.List;
import java.util.Map;

import com.example.ordermanagement.dto.OrderRequestDto;
import com.example.ordermanagement.dto.OrderResponseDto;

public interface OrderService {
     
	//To get all orders
	List<OrderResponseDto> getAllOrders();
	
	//Create a new order
	OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
	
	//Update Order
	OrderResponseDto updateOrder(Long id , Map<String , Object> updates);
	
	//Delete Order
	void deleteOrder(Long id);
	
	
}
