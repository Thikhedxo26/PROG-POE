/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginsystemv2;

import java.util.Random;

/**
 *
 * @author thikhedzo
 */
public class Login {
    

    

    String username;
    String password;
    String cellPhone;
    String firstName;
    String lastName;

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkCellPhoneNumber(String cellPhone) {
        return cellPhone.startsWith("+27") && cellPhone.length() == 12;
    }

    public boolean checkPasswordComplexity(String password) {

        return password.length() >= 8
                && password.matches(".*[A-Z].*")
                && password.matches(".*[0-9].*")
                && password.matches(".*[!@#$%^&].*");
    }

    public String registerUser(String username,
                               String password,
                               String cellPhone,
                               String firstName,
                               String lastName) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted.";
        }

        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number incorrectly formatted.";
        }

        this.username = username;
        this.password = password;
        this.cellPhone = cellPhone;
        this.firstName = firstName;
        this.lastName = lastName;

        return "User registered successfully.";
    }

    public boolean loginUser(String username, String password) {

        return this.username.equals(username)
                && this.password.equals(password);
    }
}