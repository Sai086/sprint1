package com.doconnect.userservice.service;

import com.doconnect.userservice.entity.User;
import com.doconnect.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        return repo.save(user);
    }

    public User login(String email, String password) {
        return repo.findByEmailAndPassword(email, password).orElse(null);
    }
}
