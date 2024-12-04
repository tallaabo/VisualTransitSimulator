package edu.umn.cs.csci3081w.project.model;

import com.google.gson.JsonObject;

public class TestOutputStub implements TestOutputHandler {

  private JsonObject capturedOutput;

  public void handleTestOutput(JsonObject testOutput) {
    this.capturedOutput = testOutput;
  }

  public JsonObject getCapturedOutput() {
    return capturedOutput;
  }
  
}
