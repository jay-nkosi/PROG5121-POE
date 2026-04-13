package com.mycompany.registrationpoe;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Registration reg = new Registration();
        Registration.User registeredUser = null;

        System.out.println("=== Registration System ===");

        // 1. Capture and Validate Username
        System.out.print("Enter username: ");
        String username = input.nextLine();
        if (!reg.isValidUsername(username)) {
            System.out.println("Username is not correctly formatted.");
            return;
        }

        // 2. Capture and Validate Password
        System.out.print("Enter password: ");
        String password = input.nextLine();
        if (!reg.isValidPassword(password)) {
            System.out.println("Password is not correctly formatted.");
            return;
        }

        // 3. Capture and Validate Phone
        System.out.print("Enter SA phone number (+27...): ");
        String phone = input.nextLine();
        if (!reg.isValidPhone(phone)) {
            System.out.println("Phone number is not correctly formatted.");
            return;
        }

        // Save the user
        registeredUser = new Registration.User(username, password, phone);
        System.out.println("\nRegistration Successful!");

        // --- LOGIN PROCESS ---
        System.out.println("\n=== Login ===");
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password: ");
        String loginPass = input.nextLine();

        if (loginUser.equals(registeredUser.username) && loginPass.equals(registeredUser.password)) {
            System.out.println("Login successful! Welcome " + registeredUser.username);
        } else {
            System.out.println("Login failed. Username or password incorrect.");
        }

        input.close();
    }
}