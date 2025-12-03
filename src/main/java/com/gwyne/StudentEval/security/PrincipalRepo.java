package com.gwyne.StudentEval.security;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PrincipalRepo extends JpaRepository<Principal, String> {
    Principal findByPrincipalUserName(String username);

    boolean existsPrincipalByPrincipalUserName(String adminUsername);

}
