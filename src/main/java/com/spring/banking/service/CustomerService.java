package com.spring.banking.service;

import com.spring.banking.dto.CustomerRequest;
import com.spring.banking.dto.CustomerResponse;
import java.util.List;

// Defines the methods required by CustomerService
public interface CustomerService {

    // CREATE: Create a new customer
    CustomerResponse saveCustomer(CustomerRequest request);

    // READ ALL: Retrieve all customers
    List<CustomerResponse> getAll();

    // READ BY ID: Retrieve a customer by ID
    CustomerResponse getCustomerById(Integer id);

    // UPDATE: Update a customer by ID
    CustomerResponse updatedCustomer(Integer id, CustomerRequest request);

    // DELETE: Delete a customer by ID
    void deletedCustomer(Integer id);
}