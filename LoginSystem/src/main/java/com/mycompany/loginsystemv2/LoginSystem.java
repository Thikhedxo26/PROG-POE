/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginsystemv2;

/**
 *
 * @author thikhedzo
 */

import java.util.Scanner;



public class LoginSystem {

    
    
public static void main(String[] args) {

Scanner input = new Scanner(System.in);
    Login login = new Login();
    Message msg = new Message();
    Report report = new Report();

    System.out.println("Register");

    System.out.println("Enter first name:");
    String firstName = input.nextLine();

    System.out.println("Enter last name:");
    String lastName = input.nextLine();

    // USERNAME
    String username;
    while (true) {
        System.out.println("Enter username:");
        username = input.nextLine();

        if (login.checkUserName(username)) break;

        System.out.println("Username must contain '_' and be max 5 characters.");
    }

    // PASSWORD
    String password;
    while (true) {
        System.out.println("Enter password:");
        password = input.nextLine();

        if (login.checkPasswordComplexity(password)) break;

        System.out.println("Password must have 8 chars, uppercase, number, special char.");
    }

    // CELLPHONE
    String cellPhone;
    while (true) {
        System.out.println("Enter phone number (+27):");
        cellPhone = input.nextLine();

        if (login.checkCellPhoneNumber(cellPhone)) break;

        System.out.println("Invalid phone number format.");
    }

    String message = login.registerUser(username, password, cellPhone, firstName, lastName);
    System.out.println(message);

    // LOGIN
    if (message.equals("User registered successfully.")) {

        boolean loggedIn = false;

        while (!loggedIn) {

            System.out.println("\nLOGIN");
            System.out.println("Enter username:");
            String loginUser = input.nextLine();

            System.out.println("Enter password:");
            String loginPass = input.nextLine();

            if (login.loginUser(loginUser, loginPass)) {

                loggedIn = true;

                System.out.println("Welcome " + firstName + " " + lastName);
                System.out.println("Welcome to QuickChat");

                int numMessages;
                System.out.println("How many messages would you like to send?");
                numMessages = input.nextInt();
                input.nextLine();

                int sentCounter = 0;

                while (loggedIn) {

                    // MAIN MENU
                    System.out.println("\n===== MENU =====");
                    System.out.println("1) Send Message");
                    System.out.println("2) Show Sent Messages");
                    System.out.println("3) Show Disregarded Messages");
                    System.out.println("4) Stored Messages");
                    System.out.println("5) Quit");

                    int choice = input.nextInt();
                    input.nextLine();

                    // SEND MESSAGE
                    if (choice == 1) {

                        if (sentCounter >= numMessages) {
                            System.out.println("Message limit reached.");
                            continue;
                        }

                        System.out.println("Enter recipient:");
                        String recipient = input.nextLine();

                        if (!msg.checkRecipientCell(recipient)) {
                            System.out.println("Invalid recipient number.");
                            continue;
                        }

                        System.out.println("Enter message:");
                        String userMessage = input.nextLine();

                        System.out.println(msg.checkMessageLength(userMessage));

                        if (userMessage.length() <= 250) {

                            String id = msg.generateMessageID();
                            String hash = msg.createMessageHash(id, sentCounter, userMessage);

                            System.out.println("1) Send");
                            System.out.println("2) Disregard");
                            System.out.println("3) Store");

                            int sendChoice = input.nextInt();
                            input.nextLine();

                            if (sendChoice == 1) {

                                msg.storeMessage(userMessage, recipient, "Sent", id, hash);
                                sentCounter++;

                                System.out.println("Message sent!");
                                System.out.println("ID: " + id);
                                System.out.println("Hash: " + hash);

                            } else if (sendChoice == 2) {

                                msg.storeMessage(userMessage, recipient, "Disregard", id, hash);
                                System.out.println("Message disregarded.");

                            } else if (sendChoice == 3) {

                                msg.storeMessage(userMessage, recipient, "Stored", id, hash);
                                System.out.println("Message stored.");
                            }
                        }

                    }

                    // SENT MESSAGES
                    else if (choice == 2) {
                        System.out.println("Sent messages tracked in system.");
                    }

                    // DISREGARDED
                    else if (choice == 3) {
                        System.out.println("Disregarded messages tracked in system.");
                    }

                    // STORED MESSAGES
                    else if (choice == 4) {

                        System.out.println("\n--- STORED MESSAGES ---");
                        System.out.println("1. Longest message");
                        System.out.println("2. Search by recipient");
                        System.out.println("3. Delete by hash");
                        System.out.println("4. Display report");

                        int storedChoice = input.nextInt();
                        input.nextLine();

                        if (storedChoice == 1) {
                            System.out.println(msg.getLongestStoredMessage());
                        }

                        else if (storedChoice == 2) {
                            System.out.println("Enter recipient:");
                            String rec = input.nextLine();
                            System.out.println(msg.searchByRecipient(rec));
                        }

                        else if (storedChoice == 3) {
                            System.out.println("Enter hash:");
                            String inputHash = input.nextLine();
                            System.out.println(msg.deleteByHash(inputHash));
                        }

                        else if (storedChoice == 4) {
                            System.out.println(msg.displayReport());
                        }
                    }

                    // EXIT
                    else if (choice == 5) {
                        System.out.println("Total messages sent: " + sentCounter);
                        System.out.println("Goodbye.");
                        loggedIn = false;
                    }
                }

            } else {
                System.out.println("Incorrect login, try again.");
            }
        }
    }
}
}   