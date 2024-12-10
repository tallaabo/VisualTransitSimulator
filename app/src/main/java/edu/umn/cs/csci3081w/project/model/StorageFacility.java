package edu.umn.cs.csci3081w.project.model;

/*
 * StorageFacility Class
 */
public class StorageFacility {
  private int smallBusesNum;
  private int largeBusesNum;
  private int electricTrainsNum;
  private int dieselTrainsNum;

  /**
   * Creates an empty storage facility.
   */
  public StorageFacility() {
    smallBusesNum = 0;
    largeBusesNum = 0;
    electricTrainsNum = 0;
    dieselTrainsNum = 0;
  }

  /**
   * Creates a storage facility with the given numbers.
   * @param smallBusesNum number of small buses
   * @param largeBusesNum number of large buses
   * @param electricTrainsNum number of electric trains
   * @param dieselTrainsNum number of diesel trains
   */
  public StorageFacility(int smallBusesNum, int largeBusesNum,
                         int electricTrainsNum, int dieselTrainsNum) {
    this.smallBusesNum = smallBusesNum;
    this.largeBusesNum = largeBusesNum;
    this.electricTrainsNum = electricTrainsNum;
    this.dieselTrainsNum = dieselTrainsNum;
  }

  /*
   * Get Small Bus num
   */
  public int getSmallBusesNum() {
    return smallBusesNum;
  }

  /*
   * Get Electric Train num
   */
  public int getElectricTrainsNum() {
    return electricTrainsNum;
  }

  /*
   * Set Small Bus num
   */
  public void setSmallBusesNum(int smallBusesNum) {
    this.smallBusesNum = smallBusesNum;
  }

  /*
   * Set Electric Train num
   */
  public void setElectricTrainsNum(int electricTrainsNum) {
    this.electricTrainsNum = electricTrainsNum;
  }

  /*
   * Get Large Bus num
   */
  public int getLargeBusesNum() {
    return largeBusesNum;
  }

  /*
   * Set Large Bus num
   */
  public void setLargeBusesNum(int largeBusesNum) {
    this.largeBusesNum = largeBusesNum;
  }

  /*
   * Get Diesel Train num
   */
  public int getDieselTrainsNum() {
    return dieselTrainsNum;
  }

  /*
   * Set Diesel Train num
   */
  public void setDieselTrainsNum(int dieselTrainsNum) {
    this.dieselTrainsNum = dieselTrainsNum;
  }

  /*
   *Decrease Small Bus
   */
  public void decrementSmallBusesNum() {
    smallBusesNum--;
  }

  /*
   *Decrease Large Bus
   */
  public void decrementLargeBusesNum() {
    largeBusesNum--;
  }

  /*
   *Decrease Electric Train
   */
  public void decrementElectricTrainsNum() {
    electricTrainsNum--;
  }

  /*
   *Decrease Diesel Train
   */
  public void decrementDieselTrainsNum() {
    dieselTrainsNum--;
  }

  /*
   * Increase Small Bus
   */
  public void incrementSmallBusesNum() {
    smallBusesNum++;
  }

  /*
   * Increase Large Bus
   */
  public void incrementLargeBusesNum() {
    largeBusesNum++;
  }

  /*
   * Increase Electric Train
   */
  public void incrementElectricTrainsNum() {
    electricTrainsNum++;
  }

  /*
   * Increase Diesel Train
   */
  public void incrementDieselTrainsNum() {
    dieselTrainsNum++;
  }
}
