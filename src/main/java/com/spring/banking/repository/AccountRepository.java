//មុខងារ៖ សម្រាប់ទំនាក់ទំនងជាមួយ Database។
package com.spring.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spring.banking.dto.AccountResponse;
import com.spring.banking.entity.Account;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {

    Optional<Account> findById(Integer id);





}