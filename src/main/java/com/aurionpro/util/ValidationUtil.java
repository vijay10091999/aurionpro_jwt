package com.aurionpro.util;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.aurionpro.entity.Customer;
import com.aurionpro.exception.CustomerException;
import com.aurionpro.repository.CustomerRepository;

@Component
public class ValidationUtil {

	@Autowired
	private CustomerRepository customerRepository;
	
	public Customer validateCustomer(String customerEmail) throws CustomerException {
		Optional<Customer> customer = customerRepository.findByEmail(customerEmail);
		if(!customer.isPresent()) {
			throw new CustomerException("Invalid Customer Email");
		}
		return customer.get();
	}
}
