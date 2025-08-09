package com.aurionpro.mapper;

import java.time.Instant;

import org.springframework.stereotype.Component;

import com.aurionpro.entity.Customer;
import com.aurionpro.model.CustomerDto;

@Component
public class CustomerMapper {

	public Customer toEntity(CustomerDto customerDto) {
		Customer customer = new Customer();
		customer.setCreatedOn(Instant.now());
		customer.setDeleted(false);
		customer.setEmail(customerDto.getEmail());
		customer.setName(customerDto.getName());
		customer.setPhone(customerDto.getPhone());
		customer.setPassword(customerDto.getPassword());
		return customer;
	}
	
	public CustomerDto toDto(Customer customer) {
		CustomerDto customerDto = new CustomerDto();
		customerDto.setEmail(customer.getEmail());
		customerDto.setName(customer.getName());
		customerDto.setPhone(customer.getPhone());
		customerDto.setId(customer.getId());
		return customerDto;
	}
}
