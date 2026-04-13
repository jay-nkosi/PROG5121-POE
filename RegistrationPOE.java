/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationpoe;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class RegistrationPOE {


public class User {
    String username;
    String password;
    String phoneNumber;

    public User(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public static boolean isValidUsername(String username) {
        return username.contains("_") && username.indexOf("_") <= 5;
    }

    public static boolean isValidPassword(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$%^&*()].*");
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("^\\+27[0-9]{9}$");
    }

    public User registerUser() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Registration ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();
        if (!isValidUsername(username)) {
            System.out.println("Username is not correctly formatted.");
            return null;
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();
        if (!isValidPassword(password)) {
            System.out.println("Password is not correctly formatted.");
            return null;
        }

        System.out.print("Enter SA phone number (+27...): ");
        String phone = input.nextLine();
        if (!isValidPhone(phone)) {
            System.out.println("Phone number is not correctly formatted.");
            return null;
        }

        System.out.println("Registration successful!");
        return new User(username, password, phone);
    }
}
}
