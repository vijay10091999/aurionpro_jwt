package com.aurionpro.service;

import com.aurionpro.entity.Customer;
import com.aurionpro.exception.CustomerException;
import com.aurionpro.model.AuthRequest;

public interface AuthService {

	String loginCustomer(AuthRequest authRequest) throws CustomerException ;

	Customer getCustomerDetailsFromLoginToken(String authorization) throws NumberFormatException, CustomerException;
}
