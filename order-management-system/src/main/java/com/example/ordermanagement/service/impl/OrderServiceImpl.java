package com.example.ordermanagement.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.ordermanagement.dto.EmployeeDto;
import com.example.ordermanagement.dto.OrderRequestDto;
import com.example.ordermanagement.dto.OrderResponseDto;
import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.mapper.OrderMapper;
import com.example.ordermanagement.repository.OrderRepository;
import com.example.ordermanagement.service.OrderService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    
	private final OrderRepository orderRepository;
	
	private final OrderMapper orderMapper;
	
	private final RestTemplate restTemplate;
	
	
	//To get all orders
	public List<OrderResponseDto> getAllOrders() {
		log.info("Fetching all orders");
		return orderRepository.findAll()
				.stream()
				.map(orderMapper::toResponseDto)
				.collect(Collectors.toList());
	}
	
	//create a new order
	@Override
	public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
		
		log.info("calling Employee Service API");
	 
	    String url = "http://localhost:8080/api/employees/2";
	    
	    try {
	    EmployeeDto employee = restTemplate.getForObject(
	            url,
	            EmployeeDto.class
	    );
	 
	    log.info("Employee fetched successfully: {}",
            employee.getFirstName());
	    }catch (RestClientException e) {
	        log.error("Employee Service unavailable :{} ", e.getMessage());
	        }
	    
    //     log.info("Employee Response:{} ", employee);
	 
	    log.info("Creating a new order for product: {}",
	            orderRequestDto.getProductName());
	 
	    Order order = orderMapper.toEntity(orderRequestDto);
	 
	    Order savedOrder = orderRepository.save(order);
	    
	    log.info("Order created successfully with id: {}",
	            savedOrder.getId());
	 
	    return orderMapper.toResponseDto(savedOrder);
	}
	
	
	//update order
	public OrderResponseDto updateOrder(Long id, java.util.Map<String, Object> updates) {
		log.info("Updating order with id: {}", id);
		Order order = orderRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
		
		if (updates.containsKey("productName")) {
			order.setProductName((String) updates.get("productName"));
		}
		if (updates.containsKey("quantity")) {
			order.setQuantity((Integer) updates.get("quantity"));
		}
		if (updates.containsKey("totalPrice")) {
			order.setTotalPrice((java.math.BigDecimal) updates.get("totalPrice"));
		}
		if (updates.containsKey("orderDate")) {
			order.setOrderDate((java.time.LocalDateTime) updates.get("orderDate"));
		}
		if (updates.containsKey("customerName")) {
			order.setCustomerName((String) updates.get("customerName"));
		}
		if (updates.containsKey("orderStatus")) {
			order.setOrderStatus((String) updates.get("orderStatus"));
		}
		
		Order updatedOrder = orderRepository.save(order);
		return orderMapper.toResponseDto(updatedOrder);
		
	}
	
	//delete order
	public void deleteOrder(Long id) {
		log.info("Deleting order with id: {}", id);
		Order order = orderRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
		orderRepository.delete(order);
		log.info("Order deleted successfully" );
	}
}
