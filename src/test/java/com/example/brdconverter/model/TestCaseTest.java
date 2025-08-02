package com.example.brdconverter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestCaseTest {
    
    @Test
    void testCreateTestCase() {
        TestCase testCase = new TestCase(
            "TC001", "User Login", "User is on login page", 
            "1. Enter username\n2. Enter password\n3. Click login", 
            "User should be logged in successfully", "", "Not Executed", ""
        );
        
        assertEquals("TC001", testCase.testCaseId());
        assertEquals("User Login", testCase.testScenario());
        assertEquals("User is on login page", testCase.preconditions());
        assertEquals("1. Enter username\n2. Enter password\n3. Click login", testCase.testSteps());
        assertEquals("User should be logged in successfully", testCase.expectedResult());
        assertEquals("", testCase.actualResult());
        assertEquals("Not Executed", testCase.status());
        assertEquals("", testCase.remarks());
    }
    
    @Test
    void testCreateFromGptResponse() {
        TestCase testCase = TestCase.createFromGptResponse(
            "TC001", "User Login", "User is on login page", 
            "1. Enter username\n2. Enter password\n3. Click login", 
            "User should be logged in successfully"
        );
        
        assertEquals("TC001", testCase.testCaseId());
        assertEquals("User Login", testCase.testScenario());
        assertEquals("User is on login page", testCase.preconditions());
        assertEquals("1. Enter username\n2. Enter password\n3. Click login", testCase.testSteps());
        assertEquals("User should be logged in successfully", testCase.expectedResult());
        assertEquals("", testCase.actualResult());
        assertEquals("Not Executed", testCase.status());
        assertEquals("", testCase.remarks());
    }
    
    @Test
    void testToArray() {
        TestCase testCase = new TestCase(
            "TC001", "User Login", "User is on login page", 
            "1. Enter username\n2. Enter password\n3. Click login", 
            "User should be logged in successfully", "Passed", "Pass", "Test passed successfully"
        );
        
        String[] array = testCase.toArray();
        
        assertEquals(8, array.length);
        assertEquals("TC001", array[0]);
        assertEquals("User Login", array[1]);
        assertEquals("User is on login page", array[2]);
        assertEquals("1. Enter username\n2. Enter password\n3. Click login", array[3]);
        assertEquals("User should be logged in successfully", array[4]);
        assertEquals("Passed", array[5]);
        assertEquals("Pass", array[6]);
        assertEquals("Test passed successfully", array[7]);
    }
} 