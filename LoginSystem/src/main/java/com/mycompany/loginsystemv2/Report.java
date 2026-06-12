/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginsystemv2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;


/**
 *
 * @author thikhedzo
 */
public class Report {
 

 // Arrays
    String[] recipients = new String[100];
    String[] messages = new String[100];

    int count = 0;

    //READ JSON FILE INTO ARRAYS
    public void readJsonFile() {

        try {
            InputStream is = getClass().getResourceAsStream("/storedMessage.json");

            if (is == null) {
                System.out.println("JSON file not found!");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line;
            String recipient = "";
            String message = "";

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.contains("\"recipient\"")) {
                    recipient = line.split(":")[1].replace(",", "")
                            .replace("\"", "").trim();
                }

                if (line.contains("\"message\"")) {
                    message = line.split(":")[1].replace(",", "")
                            .replace("\"", "").trim();

                    recipients[count] = recipient;
                    messages[count] = message;
                    count++;
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error reading JSON: " + e.getMessage());
        }
    }

    //LONGEST MESSAGE
    public String getLongestMessage() {

        String longest = "";

        for (int i = 0; i < count; i++) {
            if (messages[i] != null && messages[i].length() > longest.length()) {
                longest = messages[i];
            }
        }

        return longest;
    }

    //SEARCH BY RECIPIENT
    public String searchByRecipient(String rec) {

        String result = "";

        for (int i = 0; i < count; i++) {
         if (recipients[i] != null && recipients[i].equals(rec)){   
                result += messages[i] + "\n";
            }
        }

        return result;
    }

    //DELETE BY MESSAGE
    public String deleteMessage(String text) {

        for (int i = 0; i < count; i++) {
            if (messages[i].equals(text)) {
                messages[i] = null;
                recipients[i] = null;
                return "Message deleted";
            }
        }

        return "Not found";
    }

    // DISPLAY REPORT
    public String displayReport() {

        String report = "";

        for (int i = 0; i < count; i++) {

            if (messages[i] != null) {
                report += "Recipient: " + recipients[i] + "\n";
                report += "Message: " + messages[i] + "\n";
                report += "-----------------\n";
            }
        }

        return report;
    }
}
    