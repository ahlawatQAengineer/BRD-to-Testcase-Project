package com.example.brdconverter.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Record representing a test case in JSON format as returned by OpenAI.
 */
public record TestCaseJson(
    @JsonProperty("TestCaseID") String testCaseId,
    @JsonProperty("TestScenario") String testScenario,
    @JsonProperty("Preconditions") String preconditions,
    @JsonProperty("TestSteps") String testSteps,
    @JsonProperty("ExpectedResult") String expectedResult,
    @JsonProperty("ActualResult") String actualResult,
    @JsonProperty("Status") String status,
    @JsonProperty("Remarks") String remarks
) {
    
    /**
     * Converts this JSON test case to a TestCase record.
     */
    public TestCase toTestCase() {
        return new TestCase(
            testCaseId != null ? testCaseId : "",
            testScenario != null ? testScenario : "",
            preconditions != null ? preconditions : "",
            testSteps != null ? testSteps : "",
            expectedResult != null ? expectedResult : "",
            actualResult != null ? actualResult : "",
            status != null ? status : "Not Executed",
            remarks != null ? remarks : ""
        );
    }
} 