package com.nadhem.users.service;

import com.nadhem.users.entities.Role;
import com.nadhem.users.entities.User;
import com.nadhem.users.register.RegistationRequest;

public interface UserService {
    User saveUser(User user);
    User findUserByUsername (String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
    java.util.List<User> findAllUsers();
    User registerUser(RegistationRequest request);
    User validateToken(String code);
}
