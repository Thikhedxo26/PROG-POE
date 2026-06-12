/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.loginsystemv2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author thikhedzo
 */
public class MessageTest {
    


    
    @Test
    public void testCheckMessageID() {
        Message msg = new Message();

        assertTrue(msg.checkMessageID("1234567890")); // 10 chars OK
        assertFalse(msg.checkMessageID("12345678901")); // >10 fails
    }

   
    @Test
    public void testRecipientValid() {
        Message msg = new Message();

        assertTrue(msg.checkRecipientCell("+27718693002"));
    }

    @Test
    public void testRecipientInvalid() {
        Message msg = new Message();

        assertFalse(msg.checkRecipientCell("08575975889"));
        assertFalse(msg.checkRecipientCell("+271234567890")); // too long
    }


    @Test
    public void testMessageLengthSuccess() {
        Message msg = new Message();

        assertEquals(
            "Message ready to send.",
            msg.checkMessageLength("Hi Mike, can you join us for dinner tonight?")
        );
    }

    @Test
    public void testMessageLengthFailure() {
        Message msg = new Message();

        String longMessage = "a".repeat(260);

        assertTrue(msg.checkMessageLength(longMessage)
            .contains("Message exceeds 250 characters"));
    }

  
    @Test
    public void testCreateMessageHash() {
        Message msg = new Message();

        assertEquals(
            "00:0:HIMIKE",
            msg.createMessageHash("0012345678", 0, "Hi Mike")
        );
    }

    
    @Test
    public void testAddMessageCounter() {
        Message msg = new Message();

        msg.addMessage();
        msg.addMessage();
        msg.addMessage();

        assertEquals(3, msg.returnTotalMessages());
    }

    
    @Test
    public void testStoreAndSearchByRecipient() {
        Message msg = new Message();

        msg.storeMessage("Hello", "+27718693002", "Stored", "01", "AA:0:HELLO");

        String result = msg.searchByRecipient("+27718693002");

        assertTrue(result.contains("Hello"));
    }

    
    @Test
    public void testLongestStoredMessage() {
        Message msg = new Message();

        msg.storeMessage("Hi", "+27", "Stored", "01", "AA:0:HI");
        msg.storeMessage("This is a longer message", "+27", "Stored", "02", "BB:0:TEST");

        assertEquals("This is a longer message", msg.getLongestStoredMessage());
    }

    
    @Test
    public void testDeleteByHash() {
        Message msg = new Message();

        msg.storeMessage("Hello", "+27", "Stored", "01", "AA:0:HELLO");

        String result = msg.deleteByHash("AA:0:HELLO");

        assertTrue(result.contains("successfully deleted"));
    }

    
    @Test
    public void testDisplayReport() {
        Message msg = new Message();

        msg.storeMessage("Hello", "+27", "Stored", "01", "AA:0:HELLO");

        String report = msg.displayReport();

        assertTrue(report.contains("Message ID"));
        assertTrue(report.contains("Recipient"));
        assertTrue(report.contains("Hash"));
    }
}

