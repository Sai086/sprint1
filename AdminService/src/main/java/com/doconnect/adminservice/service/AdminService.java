package com.doconnect.adminservice.service;

import com.doconnect.adminservice.entity.Admin;
import com.doconnect.adminservice.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    private final AdminRepository repo;

    public AdminService(AdminRepository repo) {
        this.repo = repo;
    }

    public Admin register(Admin admin) {
        return repo.save(admin);
    }

    public Admin login(String email, String password) {
        return repo.findByEmailAndPassword(email, password).orElse(null);
    }
}
