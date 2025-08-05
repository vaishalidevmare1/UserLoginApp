package com.service;

import com.dao.UserDao;
import com.entity.UserRegistration;
import com.frontend.Email;
import com.frontend.MailSender;

public class UserService {

    private UserDao dao = new UserDao();

    public String registerUser(UserRegistration user) {
        user.setPassword(Email.encrypt(user.getPassword())); // encrypt password

        boolean isRegistered = dao.register(user);

        if (isRegistered) {
            // ✅ Send mail on successful registration
            MailSender.sendMail(
                user.getEmail(),
                "Welcome to the App!",
                "Hi " + user.getName() + ",\n\nYou have successfully registered.\n\nThank you!"
            );
            return "✅ Registration Successful!";
        } else {
            return "❌ Email already exists!";
        }

    }
    public String loginUser(String email, String password) {
    	String encryptedPass = Email.encrypt(password);
        boolean result = dao.checkLogin(email, encryptedPass);

        if (result) {
            // ✅ Send email on successful login
            MailSender.sendMail(
                email,
                "Login Alert",
                "Hi,\nYou have successfully logged in to the application."
            );
            return "✅ Login Successful!";
        } else {
            return "❌ Invalid email or password!";
        }
    }
    public String resetPassword(String email, String newPassword) {
        String encryptedPassword = Email.encrypt(newPassword);
        boolean updated = dao.updatePassword(email, encryptedPassword);

        if (updated) {
            return "🔁 Password updated successfully!";
        } else {
            return "❌ Email not found!";
        }
    }



}


