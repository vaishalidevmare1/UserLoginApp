package com.frontend;

import java.util.Scanner;
import com.controller.UserController;

public class UserForgotPassword {
public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your registered email: ");
        String email = sc.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = sc.nextLine();

        UserController controller = new UserController();
        String response = controller.handleForgotPassword(email, newPassword);
        System.out.println(response);

        sc.close();
    }
}

