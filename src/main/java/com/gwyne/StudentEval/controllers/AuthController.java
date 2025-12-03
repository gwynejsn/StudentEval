package com.gwyne.StudentEval.controllers;

import com.gwyne.StudentEval.security.Role;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        Model model, Authentication auth) {
        if (auth != null && auth.isAuthenticated()) {
            return "redirect:/redirectByRole";
        }
        if (error != null) {
            model.addAttribute("error", true);
        }
        return "auth/login";
    }
}
