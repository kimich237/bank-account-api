package com.kimich.banck_account.repository;

import com.kimich.banck_account.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
