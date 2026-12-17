//មុខងារ៖ សម្រាប់រៀបចំទិន្នន័យដែលត្រូវផ្ញើត្រឡប់ទៅ Client។
package com.spring.banking.dto;

// Import Account Entity to get data from Database
import com.spring.banking.entity.Account;
import lombok.Builder;

import java.math.BigDecimal;

// @Builder: Helps create an object by setting values ​​for each individual field.
@Builder

// Response DTO: Prepare data to send back to the client
public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {
    // Convert Account Entity into AccountResponse DTO
    public static AccountResponse fromEntity(Account account) {

        // Get selected data from Entity and create Response Object
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}