package com.aryan.jobmilegi.service;

import com.aryan.jobmilegi.model.Role;
import com.aryan.jobmilegi.model.User;
import com.aryan.jobmilegi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {

        // check if email already exists
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("User already exists with this email");
        }

        return userRepository.save(user);
    }

    @Override
    public User loginUser(String email, String password) {

        // ADMIN LOGIN
        if(email.equals("admin@gmail.com") && password.equals("admin")) {
            User admin = new User();
            admin.setEmail(email);
            admin.setPassword(password);
            admin.setRole(Role.ADMIN);
            return admin;
        }

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if(optionalUser.isPresent()) {
            User user = optionalUser.get();

            if(user.getPassword().equals(password)) {
                return user;
            }
        }

        throw new RuntimeException("Invalid Credentials");
    }
}