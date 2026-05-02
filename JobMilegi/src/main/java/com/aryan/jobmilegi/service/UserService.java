package com.aryan.jobmilegi.service;

import com.aryan.jobmilegi.model.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);
}