package com.greenloop.controller;

import com.greenloop.model.User;
import com.greenloop.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GreenLoopController {

    private final UserService userService;

    public GreenLoopController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        try {
            User user = userService.loginUser(email, password);
            model.addAttribute("user", user);
            return "index";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }
    @GetMapping("/register")
public String register() {
    return "register";
}

@PostMapping("/register")
public String processRegister(
        @RequestParam String name,
        @RequestParam String email,
        @RequestParam String password,
        Model model) {

    try {
        User user = new User(name, email, password);
        userService.registerUser(user);

        return "redirect:/login";

    } catch (RuntimeException e) {
        model.addAttribute("error", e.getMessage());
        return "register";
    }
}

}