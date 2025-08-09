package com.aurionpro.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aurionpro.entity.Customer;
import com.aurionpro.exception.CustomerException;
import com.aurionpro.model.OrdersDto;
import com.aurionpro.service.AuthService;
import com.aurionpro.service.OrderService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/orders")
@Slf4j
@Tag(name = "Order Controller", description = "Order management endpoints")
public class OrderController {

	private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

	@Autowired
	private OrderService orderService;
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/add-orders")
	public ResponseEntity<OrdersDto> addOrder(@RequestBody OrdersDto ordersDto, @RequestHeader(name = "authorization",required = true) String authorization) throws CustomerException{
		logger.info("Entry into add Orders");
		Customer customer = authService.getCustomerDetailsFromLoginToken(authorization);
		return new ResponseEntity<>(orderService.addOrder(ordersDto,customer),HttpStatus.OK);
	}
	
	
	@PostMapping("/update-orders/{orderId}")
	public ResponseEntity<OrdersDto> updateOrder(@PathVariable Long orderId, @RequestBody OrdersDto ordersDto,@RequestHeader(name = "authorization",required = true) String authorization) throws CustomerException{
		logger.info("Entry into update Orders");
		Customer customer = authService.getCustomerDetailsFromLoginToken(authorization);
		return new ResponseEntity<>(orderService.updateOrder(orderId,ordersDto,customer),HttpStatus.OK);
	}
	

	@DeleteMapping("/delete-orders/{orderId}")
	public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId,@RequestHeader(name = "authorization",required = true) String authorization) throws CustomerException {
		logger.info("Entry into delete Orders");
		authService.getCustomerDetailsFromLoginToken(authorization);
		orderService.deleteOrder(orderId);
	    return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/all-orders")
	public ResponseEntity<Page<OrdersDto>> getAllorders(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "orderName") String sortBy,
			@RequestParam(defaultValue = "asc") String sortDir,@RequestHeader(name = "authorization",required = true) String authorization)  throws Exception{
		logger.info("Entry into all Orders");
		authService.getCustomerDetailsFromLoginToken(authorization);
		return new ResponseEntity<>(orderService.getAllorders(page,size, sortBy, sortDir),HttpStatus.OK);
	}
	
	@GetMapping("/view-order/{orderId}")
	public ResponseEntity<OrdersDto> viewOrder(@PathVariable Long orderId,@RequestHeader(name = "authorization",required = true) String authorization) throws CustomerException{
		logger.info("Entry into view Order");
		authService.getCustomerDetailsFromLoginToken(authorization);
		return new ResponseEntity<>(orderService.viewOrder(orderId),HttpStatus.OK);
	}
	
}