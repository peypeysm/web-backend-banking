//មុខងារ៖ សម្រាប់ទទួលទិន្នន័យពី Client។
package com.spring.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AccountRequest(
        @NotBlank(message = "Account name is required")
        String accountName,
        @NotNull(message = "Balance can not null")
        BigDecimal balance
) {
}
