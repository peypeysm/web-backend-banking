//មុខងារ៖ ប្រកាស Method សម្រាប់ Business Logic។
package com.spring.banking.service;

import org.springframework.stereotype.Service;
import com.spring.banking.dto.AccountRequest;
import com.spring.banking.dto.AccountResponse;
import com.spring.banking.entity.Account;
import com.spring.banking.repository.AccountRepository;

import java.util.List;

public interface AccountService {

    AccountResponse saveAccount(AccountRequest request);

    List<AccountResponse> getAll();

    AccountResponse getAccountById(Integer id);

    AccountResponse updatedAccount(Integer id, AccountRequest request);

    void deletedAccount(Integer id);
}