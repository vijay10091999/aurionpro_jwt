package com.aurionpro.service.impl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.aurionpro.config.JwtConfig;
import com.aurionpro.config.SecurityConfig;
import com.aurionpro.entity.Customer;
import com.aurionpro.exception.CustomerException;
import com.aurionpro.model.AuthRequest;
import com.aurionpro.repository.CustomerRepository;
import com.aurionpro.service.AuthService;
import com.aurionpro.util.JwtUtil;
import com.aurionpro.util.ValidationUtil;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class AuthServiceImpl implements AuthService{
	private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);

	private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthServiceImpl(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private JwtConfig jwtConfig;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private ValidationUtil validationUtil;
	
	@Override
	public String loginCustomer(AuthRequest authRequest) throws CustomerException {
		logger.info("Entry into loginCustomer()");

		Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
	        );
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = Jwts.builder()
        		.setClaims(getClaims(userDetails))
        		.setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plus(1, ChronoUnit.DAYS)))
                .signWith(jwtConfig.getSigningKey(),SignatureAlgorithm.HS256)
                .compact();
		logger.info("Entry into loginCustomer() token : "+token);

		return token;
	}
	
	private Map<String, Object> getClaims(UserDetails userDetails) throws CustomerException {
		logger.info("Entry into getClaims()");
		 Customer customer= validationUtil.validateCustomer(userDetails.getUsername());
		 Map<String, Object> claims = new HashMap<>();
		 claims.put("username", customer.getEmail());
		 claims.put("customerEmail", customer.getName());
		 claims.put("customerId",customer.getId());
		 return claims;
	}

	@Override
	public Customer getCustomerDetailsFromLoginToken(String authorization) throws NumberFormatException, CustomerException {
		logger.info("Entry into getCustomerDetailsFromLoginToken()");
		String token = authorization.replace("Bearer ", "");
		String username = jwtUtil.extractUsername(token);
		return validationUtil.validateCustomer(username);
	}
}
