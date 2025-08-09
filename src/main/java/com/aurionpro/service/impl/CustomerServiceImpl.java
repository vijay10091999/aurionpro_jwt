package com.aurionpro.service.impl;

import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.aurionpro.entity.Customer;
import com.aurionpro.mapper.CustomerMapper;
import com.aurionpro.model.CustomerDto;
import com.aurionpro.repository.CustomerRepository;
import com.aurionpro.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);
	
	@Autowired
	private CustomerMapper customerMapper;
	
	@Autowired
	private CustomerRepository customerRepository;
	

    @Autowired
    private PasswordEncoder passwordEncoder;

	@Override
	public CustomerDto registerCustomer(CustomerDto customerDto) {
		logger.info("Entry into register customer");
		Customer customer = customerMapper.toEntity(customerDto);
		customer.setPassword(passwordEncoder.encode(customer.getPassword())); 
		customerRepository.save(customer);
		return customerMapper.toDto(customer);
	}
	
	 public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
	        Customer customer = customerRepository.findByEmail(email)
	            .orElseThrow(() -> new UsernameNotFoundException("Customer not found with email: " + email));

	        return new org.springframework.security.core.userdetails.User(
	                customer.getEmail(),
	                customer.getPassword(),
	                new ArrayList<>() // No roles for now
	        );
	    }
}
