package com.gwyne.StudentEval.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class WelcomeController {

    @GetMapping()
    public String home(Model model, Authentication auth) {
        if (auth != null && auth.isAuthenticated()) {
            return "redirect:/redirectByRole";
        }
        model.addAttribute("pageTitle", "Student Evaluation");
        return "welcome";
    }
}

