package com.nadhem.users.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nadhem.users.entities.Role;
import com.nadhem.users.entities.User;
import com.nadhem.users.entities.VerificationToken;
import com.nadhem.users.exception.EmailAlreadyExistsException;
import com.nadhem.users.exception.ExpiredTokenException;
import com.nadhem.users.exception.InvalidTokenException;
import com.nadhem.users.register.RegistationRequest;
import com.nadhem.users.repos.RoleRepository;
import com.nadhem.users.repos.UserRepository;
import com.nadhem.users.repos.VerificationTokenRepository;

@Transactional
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRep;
    
    @Autowired
    RoleRepository roleRep;
    
    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    VerificationTokenRepository verificationTokenRepo;

    @Autowired
    EmailService emailService;

    @Override
    public User saveUser(User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRep.save(user);
    }

    @Override
    public User addRoleToUser(String username, String rolename) {
        User usr = userRep.findByUsername(username);
        Role r = roleRep.findByRole(rolename);
        usr.getRoles().add(r);
        return usr;
    }

    @Override
    public Role addRole(Role role) {
        return roleRep.save(role);
    }

    @Override
    public User findUserByUsername(String username) {
        return userRep.findByUsername(username);
    }

    @Override
    public java.util.List<User> findAllUsers() {
        return userRep.findAll();
    }

    @Override
    public User registerUser(RegistationRequest request) {
        User optionalUser = userRep.findByUsername(request.getUsername());
        if (optionalUser != null) {
            throw new EmailAlreadyExistsException("User with username " + request.getUsername() + " already exists");
        }

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        newUser.setEnabled(false);

        // Ajouter le rôle par défaut
        Role role = roleRep.findByRole("USER");
        List<Role> roles = new ArrayList<>();
        roles.add(role);
        newUser.setRoles(roles);

        userRep.save(newUser);

        // Générer le code de validation (6 chiffres)
        String code = this.generateCode();
        System.out.println("******************************************");
        System.out.println("CODE DE VALIDATION GÉNÉRÉ : " + code);
        System.out.println("******************************************");

        VerificationToken verificationToken = new VerificationToken(code, newUser);
        verificationTokenRepo.save(verificationToken);

        // Envoyer l'email
        sendEmail(newUser, code);

        return newUser;
    }

    private String generateCode() {
        Random random = new Random();
        Integer code = 100000 + random.nextInt(900000);
        return code.toString();
    }

    private void sendEmail(User user, String code) {
        String body = "<h1>Hello " + user.getUsername() + "</h1>" +
                      "Your verification code is <b>" + code + "</b>";
        emailService.sendEmail(user.getEmail(), body);
    }

    @Override
    public User validateToken(String code) {
        VerificationToken token = verificationTokenRepo.findByToken(code);
        if (token == null) {
            throw new InvalidTokenException("Invalid token");
        }

        User user = token.getUser();
        Calendar calendar = Calendar.getInstance();
        if ((token.getExpirationTime().getTime() - calendar.getTime().getTime()) <= 0) {
            verificationTokenRepo.delete(token);
            throw new ExpiredTokenException("Expired token");
        }

        user.setEnabled(true);
        userRep.save(user);
        verificationTokenRepo.delete(token);
        return user;
    }
}

