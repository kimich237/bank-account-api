package com.kimich.banck_account.repository;

import com.kimich.banck_account.entity.Account;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, UUID> {

}
