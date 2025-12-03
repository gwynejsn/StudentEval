package com.gwyne.StudentEval.security;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RedirectController {

    @GetMapping("/redirectByRole")
    public String redirect(Authentication auth) {

        String role = auth.getAuthorities().iterator().next().getAuthority();

        return switch (role) {
            case "ROLE_ADMIN" -> "redirect:/admin/dashboard";
            case "ROLE_PROFESSOR" -> "redirect:/professor/dashboard";
            case "ROLE_STUDENT" -> "redirect:/student/dashboard";
            default -> "redirect:/login?error";
        };
    }
}

