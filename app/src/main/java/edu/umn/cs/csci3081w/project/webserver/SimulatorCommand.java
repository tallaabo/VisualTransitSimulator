package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonObject;

/**
 * Abstract class for simulator commands.
 */
public abstract class SimulatorCommand {
  
  /*
   * execute command
   * @param session: web server session
   * @param command: command to execute
   */
  public abstract void execute(WebServerSession session, JsonObject command);
}
