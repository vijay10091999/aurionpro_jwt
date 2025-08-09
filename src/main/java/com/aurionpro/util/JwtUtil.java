package com.aurionpro.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.aurionpro.config.JwtConfig;
import com.aurionpro.controller.OrderController;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);

	@Autowired
	private JwtConfig jwtConfig;
	
	public String extractUsername(String token) {
		logger.info("Entry into extractUsername()");
        return extractAllClaims(token).get("username",String.class);
    }

    public boolean validateToken(String token, UserDetails userDetails) {
		logger.info("Entry into validateToken()");
        return extractUsername(token).equals(userDetails.getUsername());
    }

    private Claims extractAllClaims(String token) {
		logger.info("Entry into extractAllClaims()");
        return Jwts.parserBuilder()
                   .setSigningKey(Keys.hmacShaKeyFor(jwtConfig.getSigningKey().getEncoded()))
                   .build()
                   .parseClaimsJws(token)
                   .getBody();
    }
}
