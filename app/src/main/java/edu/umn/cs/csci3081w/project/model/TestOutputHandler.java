package edu.umn.cs.csci3081w.project.model;

import com.google.gson.JsonObject;

public interface TestOutputHandler {

  void handleTestOutput(JsonObject testOutput);
  
}
