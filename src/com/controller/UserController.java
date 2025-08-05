package com.controller;

import com.entity.UserRegistration;
import com.service.UserService;

public class UserController {

    public String handleUserRegistration(String name, String email, String password) {
        UserRegistration user = new UserRegistration();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        UserService service = new UserService();
        return service.registerUser(user);
    }

    public String handleLogin(String email, String password) {
        UserService service = new UserService();
        return service.loginUser(email, password);
    }

    public String handleForgotPassword(String email, String newPassword) {
        UserService service = new UserService();
        return service.resetPassword(email, newPassword);
    }

}
