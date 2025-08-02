package com.example.brdconverter.model;

/**
 * Record representing a test case with all required fields.
 */
public record TestCase(
    String testCaseId,
    String testScenario,
    String preconditions,
    String testSteps,
    String expectedResult,
    String actualResult,
    String status,
    String remarks
) {
    
    /**
     * Creates a TestCase with default values for actualResult, status, and remarks.
     */
    public static TestCase createFromGptResponse(String testCaseId, String testScenario, 
                                               String preconditions, String testSteps, 
                                               String expectedResult) {
        return new TestCase(testCaseId, testScenario, preconditions, testSteps, 
                          expectedResult, "", "Not Executed", "");
    }
    
    /**
     * Returns the test case as a string array for Excel writing.
     */
    public String[] toArray() {
        return new String[]{
            testCaseId,
            testScenario,
            preconditions,
            testSteps,
            expectedResult,
            actualResult,
            status,
            remarks
        };
    }
} 