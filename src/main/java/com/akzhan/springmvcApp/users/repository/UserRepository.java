package com.akzhan.springmvcApp.users.repository;

import com.akzhan.springmvcApp.users.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
