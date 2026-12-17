package com.spring.banking.controller;

import com.spring.banking.dto.CustomerRequest;
import com.spring.banking.dto.CustomerResponse;
import com.spring.banking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController: Defines this class as a REST API Controller
// @RequestMapping: Sets the base URL for the Customer API
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    // Store CustomerService to call various functions
    private final CustomerService customerService;

    // Constructor Injection: Receives CustomerService from Spring
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Create Customer: Create a new Customer (HTTP POST)
    @PostMapping
    public ResponseEntity<CustomerResponse> saveCustomer(
            @Valid @RequestBody CustomerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.saveCustomer(request));
    }

    // READ ALL: Retrieve all customers (HTTP GET)
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAll() {

        // 200 OK: Return the list of customers to the client
        return ResponseEntity.ok(customerService.getAll());
    }

    // READ BY ID: Retrieve a customer by ID (HTTP GET)
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @PathVariable Integer id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    // Update Customer: Update customer information by ID (HTTP PUT)
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updatedCustomer(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerRequest request) {

        // Receive the ID and updated data, then pass them to the Service
        return ResponseEntity.ok(
                customerService.updatedCustomer(id, request));
    }

    // DELETE: Delete a customer by ID (HTTP DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletedCustomer(
            @PathVariable Integer id) {

        customerService.deletedCustomer(id);

        // 204 NO CONTENT: Successfully deleted without returning a response body
        return ResponseEntity.noContent().build();
    }
}
