package com.aurionpro.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrdersDto {

    private Long id;

    private Date orderDate;

    private String orderName;

    private BigDecimal amount;
    
    private Instant createdOn;

    private Instant updatedOn;

    private boolean isDeleted;
    
    private Long customerId;
}
