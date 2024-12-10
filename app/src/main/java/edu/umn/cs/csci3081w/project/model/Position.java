package edu.umn.cs.csci3081w.project.model;

/*
 * Position class to store longitude and latitude of a location
 */
public class Position {

  private double longitude;
  private double latitude;

  /**
   * Default constructor for Position class.
   * Initializes longitude and latitude to 0.0.
   */
  public Position() {
    this.longitude = 0.0;
    this.latitude = 0.0;
  }
  
  /*
   * Constructor for Position class.
   * @param longitude The longitude of the location.
   * @param latitude The latitude of the location.
   */
  public Position(double longitude, double latitude) {
    this.longitude = longitude;
    this.latitude = latitude;
  }

  /*
   * gets longitude
   */
  public double getLongitude() {
    return longitude;
  }

  /*
   * gets latitude
   */
  public double getLatitude() {
    return latitude;
  }

}
