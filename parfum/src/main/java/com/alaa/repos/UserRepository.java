package com.alaa.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alaa.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
