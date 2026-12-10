//មុខងារ៖ សម្រាប់រៀបចំទិន្នន័យដែលត្រូវផ្ញើត្រឡប់ទៅ Client។
package com.spring.banking.dto;

import com.spring.banking.entity.Account;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {

    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
