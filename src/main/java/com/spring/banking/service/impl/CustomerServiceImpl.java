package com.spring.banking.service.impl;

import com.spring.banking.dto.CustomerRequest;
import com.spring.banking.dto.CustomerResponse;
import com.spring.banking.entity.Customer;
import com.spring.banking.exception.DuplicateResourceException;
import com.spring.banking.exception.ResourceNotFoundException;
import com.spring.banking.repository.CustomerRepository;
import com.spring.banking.service.CustomerService;
import org.springframework.stereotype.Service;
import java.util.List;

// Service Layer for Business Logic
@Service
public class CustomerServiceImpl implements CustomerService {

    // Repository for database operations
    private final CustomerRepository customerRepository;

    // Constructor Injection
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // CREATE: Create a new customer
    @Override
    public CustomerResponse saveCustomer(CustomerRequest request) {

        // Check for duplicate email
        if (customerRepository.existsByEmailIgnoreCase(request.email())) {
            throw new DuplicateResourceException(
                    "Email already exists. Please use another email address."
            );
        }

        // Check for duplicate phone
        if (customerRepository.existsByPhone(request.phone())) {
            throw new DuplicateResourceException(
                    "Phone number already exists. Please use another phone number."
            );
        }

        // Create a new Customer Entity
        Customer customer = new Customer();

        // Map request data to Entity
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());

        // Save and return Response DTO
        return CustomerResponse.fromEntity(
                customerRepository.save(customer)
        );
    }

    // READ ALL: Retrieve all customers
    @Override
    public List<CustomerResponse> getAll() {

        return customerRepository.findAll() // Get all customers
                .stream()                    // Convert List to Stream
                .map(CustomerResponse::fromEntity) // Convert Entity to DTO
                .toList();                   // Return as List
    }

    // READ BY ID: Retrieve a customer by ID
    @Override
    public CustomerResponse getCustomerById(Integer id) {

        // Find customer or throw exception
        return CustomerResponse.fromEntity(findCustomerOrThrow(id));
    }

    // UPDATE: Update customer information
    @Override
    public CustomerResponse updatedCustomer(Integer id, CustomerRequest request) {

        // Find existing customer
        Customer existingCustomer = findCustomerOrThrow(id);

        // Check duplicate email, excluding current customer
        if (customerRepository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException(
                    "Email already exists. Please use another email address."
            );
        }

        // Check duplicate phone, excluding current customer
        if (customerRepository.existsByPhoneAndIdNot(request.phone(), id)) {
            throw new DuplicateResourceException(
                    "Phone number already exists. Please use another phone number."
            );
        }

        // Update customer information
        existingCustomer.setFirstName(request.firstName());
        existingCustomer.setLastName(request.lastName());
        existingCustomer.setEmail(request.email());
        existingCustomer.setPhone(request.phone());

        // Save updated customer and return Response DTO
        return CustomerResponse.fromEntity(
                customerRepository.save(existingCustomer)
        );
    }

    // DELETE: Delete a customer by ID
    @Override
    public void deletedCustomer(Integer id) {

        // Find customer before deleting
        customerRepository.delete(findCustomerOrThrow(id));
    }

    // Reusable method to find customer by ID
    // Throw exception if not found
    private Customer findCustomerOrThrow(Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + id
                ));
    }
}