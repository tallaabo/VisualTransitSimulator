package edu.umn.cs.csci3081w.project.model;

import com.google.gson.JsonObject;

/*
 * Test Dummy class that extends the TestOutputHandler interface.
 * This class is used to capture the output of a test case and store it in a JsonObject.
 */
public class TestOutputStub implements TestOutputHandler {

  private JsonObject capturedOutput;

  /*
   * This method is called when a test output is received.
   * It stores the test output in the capturedOutput field.
   *
   * @param testOutput The JsonObject containing the test output.
   */
  public void handleTestOutput(JsonObject testOutput) {
    this.capturedOutput = testOutput;
  }

  /*
   * This method returns the captured test output.
   *
   * @return The JsonObject containing the captured test output.
   */
  public JsonObject getCapturedOutput() {
    return capturedOutput;
  }
  
}
