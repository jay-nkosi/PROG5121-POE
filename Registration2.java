/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationpoe;

/**
 *
 * @author Student
 */
public class Registration2 {static String username;
    static String password;
    static String name;
    static String surname;
    static String choice;
    static String[] taskName;
    static String[] taskDesc;
    static String[] developerName;
    static String[] taskDur;
    static int[] status;
    static String[] taskID;
    static int size = 0;

    public static void main(String[] args) {
        details();
        checkUserName();
        checkPasswordComplexity();
        loginUser();

        // Initializing the arrays
        taskName = new String[100];
        taskDesc = new String[100];
        developerName = new String[100];
        taskDur = new String[100];
        status = new int[100];
        taskID = new String[100];

        while (true) {
            // Prompting the user to choose an option
            choice = JOptionPane.showInputDialog(null, """
                                                       Please select an option to proceed with:
                                                       1. Add tasks
                                                       2. Show report
                                                       3. View all completed tasks
                                                       4. Display task with longest duration
                                                       5. Search for task
                                                       6. Search tasks by developer
                                                       7. Delete a task
                                                       0. Quit""",
                    "Welcome to EasyKanban", JOptionPane.PLAIN_MESSAGE);
            setChoice(choice);
        }
    }

    public static void details() {
        name = JOptionPane.showInputDialog("Please enter your name");
        surname = JOptionPane.showInputDialog("Enter your surname");
    }

    // Username
    public static boolean checkUserName() {
        boolean user;
        username = JOptionPane.showInputDialog(null, "Enter username");
        if (username.contains("_") && (username.length() <= 5)) {
            JOptionPane.showMessageDialog(null, "Username successfully captured");
            return true;
        } else {
            user = false;
            JOptionPane.showMessageDialog(null, """
                                               Username is not correctly formatted,
                                               please ensure that your username contains an underscore
                                               and no more than 5 characters in length""");
            checkUserName();
        }
        return user;
    }

    // Password
    public static boolean checkPasswordComplexity() {
        boolean pass;
        password = JOptionPane.showInputDialog(null, "Enter password");
        if (password.length() >= 8 && password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[!@#%^&*()-+=_].*")) {
            JOptionPane.showMessageDialog(null, "Password successfully captured");
            return true;
        } else {
            pass = false;
            JOptionPane.showMessageDialog(null, """
                                               Password is not correctly formatted,
                                               ensure that the password contains at least 8 characters,
                                               a capital letter,
                                               a number and a special character""");
            checkPasswordComplexity();
        }
        return pass;
    }

    // Login
    public static void loginUser() {
        String user2 = JOptionPane.showInputDialog("Your registration was successful, enter your username to login");
        String password2 = JOptionPane.showInputDialog("Enter your password to login");
        if (user2.equals(username) && password2.equals(password)) {
            JOptionPane.showMessageDialog(null, "Welcome " + name + " " + surname + ", It is great to see you again.");
        } else {
            JOptionPane.showMessageDialog(null, "Username or password incorrect, please try again later");
            loginUser();
        }
    }
    
}
