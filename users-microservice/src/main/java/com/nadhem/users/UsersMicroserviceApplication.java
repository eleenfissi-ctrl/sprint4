package com.nadhem.users;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import com.nadhem.users.service.UserService;
import com.nadhem.users.entities.Role;
import com.nadhem.users.entities.User;

@SpringBootApplication
public class UsersMicroserviceApplication {

    @Autowired
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(UsersMicroserviceApplication.class, args);
    }

    /*
    @PostConstruct
    void init_users() {
        // ajouter les rles
        userService.addRole(new Role(null, "ADMIN"));
        userService.addRole(new Role(null, "USER"));
        
        // ajouter les users
        userService.saveUser(new User(null, "admin", "123", true, null));
        userService.saveUser(new User(null, "nadhem", "123", true, null));
        userService.saveUser(new User(null, "yassine", "123", true, null));
        
        // ajouter les rles aux users
        userService.addRoleToUser("admin", "ADMIN");
        userService.addRoleToUser("admin", "USER");
        userService.addRoleToUser("nadhem", "USER");
        userService.addRoleToUser("yassine", "USER");
    }
    */
}
