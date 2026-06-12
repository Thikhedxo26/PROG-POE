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
public class Reporttest {
    

    @Test
    public void testGetLongestMessage() {

        Report report = new Report();

        report.messages[0] = "Hello";
        report.messages[1] = "This is the longest message";
        report.messages[2] = "Hi";
        report.count = 3;

        assertEquals("This is the longest message",
                     report.getLongestMessage());
    }

    @Test
    public void testSearchByRecipient() {

        Report report = new Report();

        report.recipients[0] = "+27838884567";
        report.messages[0] = "Where are you?";

        report.recipients[1] = "+27838884567";
        report.messages[1] = "I am leaving.";

        report.count = 2;

        String result =
                report.searchByRecipient("+27838884567");

        assertTrue(result.contains("Where are you?"));
        assertTrue(result.contains("I am leaving."));
    }

    @Test
    public void testDeleteMessage() {

        Report report = new Report();

        report.messages[0] = "Delete me";
        report.recipients[0] = "+27838884567";
        report.count = 1;

        String result =
                report.deleteMessage("Delete me");

        assertEquals("Message deleted", result);
        assertNull(report.messages[0]);
    }

    @Test
    public void testDisplayReport() {

        Report report = new Report();

        report.recipients[0] = "+27838884567";
        report.messages[0] = "Hello";
        report.count = 1;

        String result = report.displayReport();

        assertTrue(result.contains("+27838884567"));
        assertTrue(result.contains("Hello"));
    }

    @Test
    public void testReadJsonFile() {

        Report report = new Report();

        report.readJsonFile();

        assertTrue(report.count > 0);
    }
}
