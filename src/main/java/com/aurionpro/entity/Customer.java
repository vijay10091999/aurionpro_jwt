package com.aurionpro.entity;

import java.time.Instant;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TBL_CUSTOMERS", uniqueConstraints = {
    @UniqueConstraint(columnNames = "S_EMAIL")
})
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "N_ID")
    private Long id;

    @Column(name = "S_NAME", nullable = false)
    private String name;

    @Column(name = "S_EMAIL", nullable = false, unique = true)
    private String email;

    @Column(name = "S_PHONE", nullable = false)
    private String phone;

    @Column(name = "DT_CREATED_ON")
    private Instant createdOn;

    @Column(name = "DT_UPDATED_ON")
    private Instant updatedOn;

    @Column(name = "N_IS_DELETED")
    private boolean isDeleted;
    
    @Column(name = "S_PASSWORD", nullable = false)
    private String password;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Order> orders;
}
