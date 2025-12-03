package com.gwyne.StudentEval.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PrincipalService {
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private PrincipalRepo principalRepo;
    @Value("${spring.application.admin.username}")
    private String adminUsername;
    @Value("${spring.application.admin.password}")
    private String adminPassword;

    public PrincipalService(BCryptPasswordEncoder bCryptPasswordEncoder, PrincipalRepo principalRepo) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.principalRepo = principalRepo;
    }

    // used to save a user in the database
    public Principal createPrincipal(String username, String password, Role role) {
        Principal principal = new Principal();
        principal.setPrincipalUserName(username);
        principal.setPrincipalPassword(bCryptPasswordEncoder.encode(password));
        principal.setPrincipalRole(role);
        return principalRepo.save(principal);
    }

    public Principal initializeAdminPrincipal() {
        if (principalRepo.existsPrincipalByPrincipalUserName(adminUsername)) {
            return principalRepo.findByPrincipalUserName(adminUsername);
        }
        return this.createPrincipal(adminUsername, adminPassword, Role.ADMIN);
    }

}
