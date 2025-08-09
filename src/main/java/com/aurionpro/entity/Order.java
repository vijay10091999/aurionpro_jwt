package com.aurionpro.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TBL_ORDERS")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "N_ID")
    private Long id;

    @Column(name = "DT_ORDER_DATE")
    private Date orderDate;

    @Column(name = "S_ORDER_NAME")
    private String orderName;

    @Column(name = "N_AMOUNT")
    private BigDecimal amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "N_CUSTOMER_ID", nullable = false)
    private Customer customer;

    @Column(name = "DT_CREATED_ON")
    private Instant createdOn;

    @Column(name = "DT_UPDATED_ON")
    private Instant updatedOn;

    @Column(name = "N_IS_DELETED")
    @Schema(
            accessMode = Schema.AccessMode.READ_ONLY,
            description = "This field is managed internally for soft deletes."
        )
    private boolean isDeleted;

}
