package com.example.securebank.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.securebank.model.Account;

public interface AccountRepo extends JpaRepository<Account, Long> {
}
