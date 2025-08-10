package main;

public class Taxi {
    private int taxiId;
    private int customerId;
    private char pickUpLocation;
    private char dropLocation;
    private char currentLocation ='A';
    private int pickUpTime;
    private int dropTime;
    private int earnings;

    //default constructor
    public Taxi() {}

    //constructor overloading parameterized constructor
    public Taxi( Taxi taxi) {
        this.taxiId = taxi.taxiId;
        this.customerId = taxi.customerId;
        this.pickUpLocation = taxi.pickUpLocation;
        this.dropLocation = taxi.dropLocation;
        this.currentLocation = taxi.currentLocation;
        this.pickUpTime = taxi.pickUpTime;
        this.dropTime = taxi.dropTime;
        this.earnings = taxi.earnings;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setPickUpLocation(char pickUpLocation) {
        this.pickUpLocation = pickUpLocation;
    }

    public char getPickUpLocation() {
        return pickUpLocation;
    }

    public void setDropLocation(char dropLocation) {
        this.dropLocation = dropLocation;
    }

    public char getDropLocation() {
        return dropLocation;
    }

    public void setCurrentLocation(char currentLocation) {
        this.currentLocation = currentLocation;
    }

    public char getCurrentLocation() {
        return currentLocation;
    }

    public void setPickUpTime(int pickUpTime) {
        this.pickUpTime = pickUpTime;
    }

    public int getPickUpTime() {
        return pickUpTime;
    }

    public int getDropTime() {
        return dropTime;
    }

    public void setDropTime(int dropTime) {
        this.dropTime = dropTime;
    }

    public void setEarning(int earnings) {
        this.earnings = earnings;
    }

    public int getEarning() {
        return earnings;
    }

}
