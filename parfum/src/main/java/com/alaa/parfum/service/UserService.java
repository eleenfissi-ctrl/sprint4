package com.alaa.parfum.service;

import com.alaa.entities.Role;
import com.alaa.entities.User;

public interface UserService {
    void deleteAllUsers();
    void deleteAllRoles();
    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
}
