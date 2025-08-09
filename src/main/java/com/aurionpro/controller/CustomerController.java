package com.aurionpro.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aurionpro.exception.CustomerException;
import com.aurionpro.model.AuthRequest;
import com.aurionpro.model.CustomerDto;
import com.aurionpro.service.AuthService;
import com.aurionpro.service.CustomerService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/customer")
@Slf4j
@Tag(name = "Customer Controller", description = "Customer management endpoints")
public class CustomerController {
	
	private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register-customer")
	public ResponseEntity<CustomerDto> registerCustomer(@RequestBody CustomerDto customerDto){
		logger.info("Entry into register customer");
		return new ResponseEntity<>(customerService.registerCustomer(customerDto),HttpStatus.OK);
	}
	
	@PostMapping("/auth/login-customer")
	public ResponseEntity<String> loginCustomer(@RequestBody AuthRequest authRequest) throws CustomerException{
		logger.info("Entry into register customer");
		return new ResponseEntity<>(authService.loginCustomer(authRequest),HttpStatus.OK);
	}
}