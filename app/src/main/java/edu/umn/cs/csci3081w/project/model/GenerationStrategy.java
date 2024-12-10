package edu.umn.cs.csci3081w.project.model;

/*
 * Creates the interface for the generation strategy pattern
 * Comment Is here but is
 */
public interface GenerationStrategy {
  /**
 * Determines the type of vehicle to generate based on the daytime strategy pattern
 * and current storage facility availability.
 * 
 * This method implements a 2:1 ratio pattern where it attempts to generate two large 
 * buses followed by one small bus. The counter cycles from 0 to 2, where:
 * - Counter values 0 and 1: attempts to generate a large bus
 * - Counter value 2: attempts to generate a small bus
 *
 * @param storageFacility the storage facility containing available vehicles
 * @return a String indicating the type of vehicle to generate ("LARGE_BUS" or "SMALL_BUS")
 *         based on the current counter value and vehicle availability
 */
  public String getTypeOfVehicle(StorageFacility storageFacility);
}
