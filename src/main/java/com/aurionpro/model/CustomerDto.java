package com.aurionpro.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomerDto {
	
    private Long id;

    private String name;

    private String email;

    private String phone;
    
    private String password;


}
