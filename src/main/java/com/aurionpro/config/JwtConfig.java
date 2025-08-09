package com.aurionpro.config;

import java.util.Base64;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.jsonwebtoken.security.Keys;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class JwtConfig {
	private static final Logger logger = LoggerFactory.getLogger(JwtConfig.class);

    public static final String SECURITY_SCHEME_NAME = "BearerAuth";

	@Value("${jwt.secret}")
	private String secret;
	
	public SecretKey getSigningKey() {
		logger.info("Entry into getSigningKey()");
	    byte[] keyBytes = Base64.getDecoder().decode(secret);
	    return Keys.hmacShaKeyFor(keyBytes);
	}
	
	@Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info().title("Customer Order API").version("1.0").description("API for managing customers and orders"))
            .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
            .components(new Components().addSecuritySchemes(SECURITY_SCHEME_NAME,
                new SecurityScheme()
                    .name(SECURITY_SCHEME_NAME)
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")));
    }
}
