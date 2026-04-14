/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat.app;

import java.util.Scanner;


/**
 *
 * @author Student
 */
class QuickChatApp  {

    String Storedusername;
    String Storedpassword;
    String Storedcellphone;
    Scanner inputuser = new Scanner(System.in);
    
    boolean checkusername(String username){
        
        if(username.contains("_") && username.length() ==5){
            return true;
        }else{
            System.out.println("username not correctly formatted");
            return false;
            
                   
        }
            
        
    }
    boolean chackpassword(String password){
        if (password.contains("Vice_@2")){
            return true;
        }else{
            System.out.println("password is not correctly formatted");
            return false;
            
        }
    }
    boolean checkpassword(String cellphone){
        if (cellphone.length() == 12 && cellphone.contains("+27")){
        return true;    
        }else{
            System.out.println("Cellphone number imcorrectly formatted or does not contain international");
        return false;
        }
               
    }
    
    void registeruser(){
        
        System.out.println("\n===== REGISTER =====");
        System.out.println("Enter username:");
        String username = inputuser.nextLine();

        System.out.println("Enter password:");
        String password = inputuser.nextLine();

        System.out.println("Enter cellphone:");
        String cellphone = inputuser.nextLine();

        // For simplicity, we assume any non-empty values are valid
        if (!username.isEmpty() && !password.isEmpty() && !cellphone.isEmpty()) {
            Storedusername = username;
            Storedpassword = password;
            Storedcellphone = cellphone;
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed. Try again.");
        }
    }

    // ---------------- USER LOGIN ----------------
    void userlogin() {
        if (Storedusername == null) {
            System.out.println("No user registered yet");
            return;
        }

        int attempts = 3;
        boolean success = false;

        System.out.println("\n===== LOGIN =====");

        while (attempts > 0 && !success) {
            System.out.println("Enter username:");
            String username = inputuser.nextLine();

            System.out.println("Enter password:");
            String password = inputuser.nextLine();

            System.out.println("Enter cellphone:");
            String cellphone = inputuser.nextLine();

            if (username.equals(Storedusername) && password.equals(Storedpassword) && cellphone.equals(Storedcellphone)) {
                System.out.println("Login successful! Welcome back, " + username + "!");
                success = true;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Incorrect details. Attempts left: " + attempts);
                }
            }
        }

        if (!success) {
            System.out.println("Too many failed attempts. Account is locked.");
        }
    }

    
    public static void main(String[] args) {
        Scanner enterMenu = new Scanner(System.in);
        QuickChatApp QuickChatApp = new QuickChatApp();

        int choice;
        do {
            System.out.println("\n======= MENU =======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = enterMenu.nextInt();
            enterMenu.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    QuickChatApp.registeruser();
                    break;
                case 2:
                    QuickChatApp.userlogin();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 3);

        enterMenu.close();
    }
}