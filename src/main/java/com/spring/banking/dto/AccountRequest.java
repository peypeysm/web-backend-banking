//មុខងារ៖ សម្រាប់ទទួលទិន្នន័យពី Client។
package com.spring.banking.dto;

import java.math.BigDecimal;

public record AccountRequest(
        String accountName,
        BigDecimal balance
) {
}
