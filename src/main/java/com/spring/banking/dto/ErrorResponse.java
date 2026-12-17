package com.spring.banking.dto;

import java.time.LocalDateTime;
import java.util.Map;

// DTO for error responses
public record ErrorResponse(

        // Error date and time
        LocalDateTime timestamp,

        // HTTP Status Code (e.g. 400, 404, 409, 500)
        int status,

        // Error message
        String message,

        // Error details as Key-Value Pairs
        Map<String, String> errors

) {
}