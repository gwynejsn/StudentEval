package com.gwyne.StudentEval.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImp implements UserDetailsService {
    private final PrincipalRepo principalRepo;

    public UserDetailsServiceImp(PrincipalRepo principalRepo) {
        this.principalRepo = principalRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println(username + " findingggg");
        Principal principal = principalRepo.findByPrincipalUserName(username);

        if (principal == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        return new UserDetailsImp(principal);
    }
}
