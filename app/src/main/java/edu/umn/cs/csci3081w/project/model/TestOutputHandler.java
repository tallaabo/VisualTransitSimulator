package edu.umn.cs.csci3081w.project.model;

import com.google.gson.JsonObject;

/*
 * Interface for Test Dummy to be used in Test Cases
 */
public interface TestOutputHandler {

  /*
   * Handles output of a test using a test dummy
   * @param JsonObject testOutput
   */
  void handleTestOutput(JsonObject testOutput);
  
}
