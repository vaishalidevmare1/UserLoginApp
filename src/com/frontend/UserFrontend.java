package com.frontend;

import java.util.Scanner;
import com.controller.UserController;

public class UserFrontend {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        UserController controller = new UserController();
        String result = controller.handleUserRegistration(name, email, password);
        System.out.println(result);

        sc.close();
    }
}
