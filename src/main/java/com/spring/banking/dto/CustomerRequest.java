package com.spring.banking.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Locale;

// DTO: For receiving and transferring customer data
public record CustomerRequest (
        // First Name Validation: Required, letters only, maximum 50 characters
        @NotBlank(message = "First name is required")
        @Size(max =50, message = "First name must not exceed 50 characters")
        @Pattern(regexp = "^[\\p{L}\\p{M} ]+$",
                message = "First name must contain letters only.")
        String firstName,

        // Last Name Validation: Required, letters only, maximum 50 characters
        @NotBlank(message = "Last name is required")
        @Size(max = 50, message = "Last name must not exceed 50 characters")
        @Pattern(regexp = "^[\\p{L}\\p{M} ]+$",
                message = "Last name must contain letters only.")
        String lastName,

        // Email Validation: Required, must follow email format, maximum 254 characters
        @NotBlank(message = "Email is required")
        @Pattern(
                regexp = "^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9]+([.-][A-Za-z0-9]+)*\\.[A-Za-z]{2,}$",
                message = "Please enter a valid email address (e.g. name@gmail.com)."
        )
        @Size(max = 254, message = "Email must not exceed 254 characters")
        String email,

        // Phone Number Validation: Required, digits only, between 8 and 15 digits
        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^[0-9]{8,15}$",
                message ="Phone number must contain only 8 to 15 digits and" +
                        " cannot include letters or special characters.")
        String phone
) {
        // Compact Constructor: Clean input data before creating the record
        public CustomerRequest {
                // Remove leading and trailing spaces by using 'trim()'
                if (firstName != null) firstName = firstName.trim();
                if (lastName != null) lastName = lastName.trim();

                // Remove spaces and convert email to lowercase
                if (email != null) {
                        email = email.trim().toLowerCase(Locale.ROOT);
                }
        }

}
