package com.spring.banking.repository;

import com.spring.banking.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository: Marks this interface as the Repository Layer
@Repository

// Built-in CRUD methods for Customer
// Customer = Entity, Integer = Primary Key type
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    // Check if email already exists (case-insensitive)
    boolean existsByEmailIgnoreCase(String email);

    // Check if phone already exists
    boolean existsByPhone(String phone);

    // Check if email exists, excluding the current customer ID (Update)
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Integer id);

    // Check if phone exists, excluding the current customer ID (Update)
    boolean existsByPhoneAndIdNot(String phone, Integer id);
}