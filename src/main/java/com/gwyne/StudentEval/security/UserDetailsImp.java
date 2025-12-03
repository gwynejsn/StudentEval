package com.gwyne.StudentEval.security;

import com.gwyne.StudentEval.models.Student;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UserDetailsImp implements UserDetails {
    private Principal principal;

    public UserDetailsImp(Principal principal) {
        this.principal = principal;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.principal.getPrincipalRole().toString()));
    }

    @Override
    public String getPassword() {
        return this.principal.getPrincipalPassword();
    }

    @Override
    public String getUsername() {
        return this.principal.getPrincipalUserName();
    }

    public Student getStudent() {
        return principal.getStudent();
    }

    public Principal getPrincipal() {
        return principal;
    }

    public void setPrincipal(Principal principal) {
        this.principal = principal;
    }
}
