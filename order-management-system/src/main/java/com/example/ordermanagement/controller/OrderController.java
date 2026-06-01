package com.example.ordermanagement.controller;

import java.util.List;
import java.util.Map;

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

import com.example.ordermanagement.dto.OrderRequestDto;
import com.example.ordermanagement.dto.OrderResponseDto;
import com.example.ordermanagement.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor

@Tag( 
		name = "Order Management APIs",
		description = "APIs for managing orders, including creating, retrieving, updating, and deleting orders."
		)
public class OrderController {
      
	   private final OrderService orderService;
	   
	   //Get all orders
	   @GetMapping
	   public List<OrderResponseDto> getAllOrders() {
		   return orderService.getAllOrders();
	   }
	   
	   //Create a new order
	   @PostMapping
	   
	   @Operation(summary = "Create a new order")
	   public ResponseEntity<@Valid OrderRequestDto> createOrder(@Valid @RequestBody OrderRequestDto dto) {
		   OrderResponseDto createdOrder = orderService.createOrder(dto);
		   return  ResponseEntity.status( HttpStatus.CREATED).body(dto);
	   }
	   
	   
	   //Update order
	   @PatchMapping("/{id}")
	   public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
		   return ResponseEntity.ok(orderService.updateOrder(id, updates));
	   }
	   
	   
	   //Delete order
	   @DeleteMapping("/{id}")
	   public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
		   orderService.deleteOrder(id);
		   return ResponseEntity.noContent().build();
	   }
	
	   
	
}
