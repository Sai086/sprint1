package com.doconnect.userservice.controller;

import com.doconnect.userservice.entity.User;
import com.doconnect.userservice.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // Show Register Page
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Handle Register
    @PostMapping("/register")
    public String doRegister(@ModelAttribute("user") User user) {
        service.register(user);
        return "redirect:/users/login";
    }

    // Show Login Page
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    // Handle Login
    @PostMapping("/login")
    public String doLogin(@ModelAttribute("user") User user, Model model) {
        User loggedIn = service.login(user.getEmail(), user.getPassword());
        if (loggedIn != null) {
            model.addAttribute("username", loggedIn.getUsername());
            return "dashboard"; // ✅ redirect to dashboard.html
        }
        model.addAttribute("error", "Invalid email or password");
        return "login";
    }
}
