package com.spring.banking.dto;

import java.math.BigDecimal;

public record CustomerRequest (
    String firstName,
    String lastName,
    String email,
    String phone
) {

}
