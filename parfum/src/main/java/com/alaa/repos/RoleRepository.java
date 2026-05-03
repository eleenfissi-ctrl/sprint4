package com.alaa.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alaa.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    // ✅ retourne com.alaa.entities.Role et non javax.management.relation.Role
    Role findByRole(String role);
}