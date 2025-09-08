package com.doconnect.adminservice.controller;

import com.doconnect.adminservice.entity.Admin;
import com.doconnect.adminservice.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    // Show Register Page
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin_register";
    }

    // Handle Register
    @PostMapping("/register")
    public String doRegister(@ModelAttribute("admin") Admin admin) {
        service.register(admin);
        return "redirect:/admin/login";
    }

    // Show Login Page
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin_login";
    }

    // Handle Login
    @PostMapping("/login")
    public String doLogin(@ModelAttribute("admin") Admin admin, Model model) {
        Admin loggedIn = service.login(admin.getEmail(), admin.getPassword());
        if (loggedIn != null) {
            model.addAttribute("name", loggedIn.getName());
            return "admin_dashboard";
        }
        model.addAttribute("error", "Invalid email or password");
        return "admin_login";
    }
}
