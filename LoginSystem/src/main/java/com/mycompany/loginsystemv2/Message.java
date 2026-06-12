package com.mycompany.loginsystemv2;

import java.util.Random;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author thikhedzo
 */
public class Message {
 
    
    int totalMessages = 0;

    public String generateMessageID() {
        Random random = new Random();
        long number = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return String.valueOf(number);
    }

    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    public boolean checkRecipientCell(String number) {
        return number.startsWith("+27") && number.length() <= 12;
    }

    public String checkMessageLength(String message) {
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int extra = message.length() - 250;
            return "Message exceeds 250 characters by " + extra + ", please reduce the size.";
        }
    }

    public String createMessageHash(String messageID, int messageNumber, String message) {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String hash = messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + firstWord + lastWord;

        return hash.toUpperCase();
    }

    public void addMessage() {
        totalMessages++;
    }

    public int returnTotalMessages() {
        return totalMessages;
    }

   

    String[] sentMessages = new String[100];
    String[] storedMessages = new String[100];
    String[] disregardedMessages = new String[100];

    String[] messageIDs = new String[100];
    String[] messageHashes = new String[100];
    String[] recipients = new String[100];

    int sentCount = 0;
    int storedCount = 0;
    int discardCount = 0;

    int index = 0;

    // Store message based on flag
    public void storeMessage(String message, String recipient, String flag,
                             String messageID, String hash) {

        if (flag.equalsIgnoreCase("Sent")) {
            sentMessages[sentCount] = message;
            sentCount++;
        }

        else if (flag.equalsIgnoreCase("Stored")) {
            storedMessages[storedCount] = message;
            storedCount++;
        }

        else if (flag.equalsIgnoreCase("Disregard")) {
            disregardedMessages[discardCount] = message;
            discardCount++;
        }

        messageIDs[index] = messageID;
        messageHashes[index] = hash;
        recipients[index] = recipient;

        index++;
    }

  

    //  Longest stored message
    public String getLongestStoredMessage() {
        String longest = "";

        for (String msg : storedMessages) {
            if (msg != null && msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest;
    }

    //  Search by recipient
    public String searchByRecipient(String recipient) {
        String result = "";

        for (int i = 0; i < recipients.length; i++) {
            if (recipients[i] != null && recipients[i].equals(recipient)) {
                if (storedMessages[i] != null) {
                    result += storedMessages[i] + " ";
                }
                if (sentMessages[i] != null) {
                    result += sentMessages[i] + " ";
                }
            }
        }

        return result.trim();
    }

    //  Delete by hash
    public String deleteByHash(String hash) {

        for (int i = 0; i < messageHashes.length; i++) {
            if (messageHashes[i] != null && messageHashes[i].equals(hash)) {

                String deleted = storedMessages[i];

                storedMessages[i] = null;
                messageHashes[i] = null;
                messageIDs[i] = null;
                recipients[i] = null;

                return "Message: \"" + deleted + "\" successfully deleted.";
            }
        }

        return "Message not found.";
    }

    // Full report
    public String displayReport() {

        String report = "";

        for (int i = 0; i < messageIDs.length; i++) {
            if (messageIDs[i] != null) {

                report += "Message ID: " + messageIDs[i] + "\n"
                        + "Recipient: " + recipients[i] + "\n"
                        + "Hash: " + messageHashes[i] + "\n"
                        + "--------------------------\n";
            }
        }

        return report;
    }
}
   

