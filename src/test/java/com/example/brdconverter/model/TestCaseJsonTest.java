package com.example.brdconverter.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestCaseJsonTest {
    
    @Test
    void testCreateTestCaseJson() {
        TestCaseJson testCaseJson = new TestCaseJson(
            "TC001", "User Login", "User is on login page", 
            "1. Enter username\n2. Enter password\n3. Click login", 
            "User should be logged in successfully", "", "Not Executed", ""
        );
        
        assertEquals("TC001", testCaseJson.testCaseId());
        assertEquals("User Login", testCaseJson.testScenario());
        assertEquals("User is on login page", testCaseJson.preconditions());
        assertEquals("1. Enter username\n2. Enter password\n3. Click login", testCaseJson.testSteps());
        assertEquals("User should be logged in successfully", testCaseJson.expectedResult());
        assertEquals("", testCaseJson.actualResult());
        assertEquals("Not Executed", testCaseJson.status());
        assertEquals("", testCaseJson.remarks());
    }
    
    @Test
    void testToTestCase() {
        TestCaseJson testCaseJson = new TestCaseJson(
            "TC001", "User Login", "User is on login page", 
            "1. Enter username\n2. Enter password\n3. Click login", 
            "User should be logged in successfully", "Passed", "Pass", "Test passed successfully"
        );
        
        TestCase testCase = testCaseJson.toTestCase();
        
        assertEquals("TC001", testCase.testCaseId());
        assertEquals("User Login", testCase.testScenario());
        assertEquals("User is on login page", testCase.preconditions());
        assertEquals("1. Enter username\n2. Enter password\n3. Click login", testCase.testSteps());
        assertEquals("User should be logged in successfully", testCase.expectedResult());
        assertEquals("Passed", testCase.actualResult());
        assertEquals("Pass", testCase.status());
        assertEquals("Test passed successfully", testCase.remarks());
    }
    
    @Test
    void testToTestCaseWithNullValues() {
        TestCaseJson testCaseJson = new TestCaseJson(
            null, null, null, null, null, null, null, null
        );
        
        TestCase testCase = testCaseJson.toTestCase();
        
        assertEquals("", testCase.testCaseId());
        assertEquals("", testCase.testScenario());
        assertEquals("", testCase.preconditions());
        assertEquals("", testCase.testSteps());
        assertEquals("", testCase.expectedResult());
        assertEquals("", testCase.actualResult());
        assertEquals("Not Executed", testCase.status());
        assertEquals("", testCase.remarks());
    }
    
    @Test
    void testJsonSerialization() throws Exception {
        TestCaseJson testCaseJson = new TestCaseJson(
            "TC001", "User Login", "User is on login page", 
            "1. Enter username\n2. Enter password\n3. Click login", 
            "User should be logged in successfully", "", "Not Executed", ""
        );
        
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(testCaseJson);
        
        assertTrue(json.contains("\"TestCaseID\":\"TC001\""));
        assertTrue(json.contains("\"TestScenario\":\"User Login\""));
        assertTrue(json.contains("\"Preconditions\":\"User is on login page\""));
        assertTrue(json.contains("\"TestSteps\":\"1. Enter username\\n2. Enter password\\n3. Click login\""));
        assertTrue(json.contains("\"ExpectedResult\":\"User should be logged in successfully\""));
    }
    
    @Test
    void testJsonDeserialization() throws Exception {
        String json = """
            {
                "TestCaseID": "TC001",
                "TestScenario": "User Login",
                "Preconditions": "User is on login page",
                "TestSteps": "1. Enter username\\n2. Enter password\\n3. Click login",
                "ExpectedResult": "User should be logged in successfully",
                "ActualResult": "",
                "Status": "Not Executed",
                "Remarks": ""
            }
            """;
        
        ObjectMapper mapper = new ObjectMapper();
        TestCaseJson testCaseJson = mapper.readValue(json, TestCaseJson.class);
        
        assertEquals("TC001", testCaseJson.testCaseId());
        assertEquals("User Login", testCaseJson.testScenario());
        assertEquals("User is on login page", testCaseJson.preconditions());
        assertEquals("1. Enter username\n2. Enter password\n3. Click login", testCaseJson.testSteps());
        assertEquals("User should be logged in successfully", testCaseJson.expectedResult());
        assertEquals("", testCaseJson.actualResult());
        assertEquals("Not Executed", testCaseJson.status());
        assertEquals("", testCaseJson.remarks());
    }
} 