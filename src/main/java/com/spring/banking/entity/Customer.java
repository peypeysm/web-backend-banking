// Customer ជា entity ដែលតំណាងឱ្យ table customers ក្នុង database
package com.spring.banking.entity;

import jakarta.persistence.*;
import lombok.*;

// Entity mapped to the "customers" table
// Lombok: create Getter, Setter and Constructors auto
@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor  // required by JPA
@AllArgsConstructor

public class Customer {

    @Id // primary key, auto-incremented
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Database create ID auto (Auto Increment)
    private Integer id;

    private String firstName;

    private String lastName;

    // Email must be unique and cannot be NULL
    @Column(unique = true, nullable = false)   // no duplicate or null email
    private String email;

    // Phone must be unique and cannot be NULL
    @Column(unique = true, nullable = false)    // no duplicate or null phone
    private String phone;
}
