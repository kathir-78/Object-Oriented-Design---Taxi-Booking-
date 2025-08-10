package main;

import java.util.ArrayList;

public class Booking {

    private ArrayList<Taxi> availableTaxis = new ArrayList<>();
    private ArrayList<Taxi> historyOfBookedTaxi = new ArrayList<>();

    private int limitedTaxies = 4;
    private int taxiIdGenerator = 1;
    private int customerIdGenerator = 1;
    private static final int EARNING_RATE = 200;


    public String bookTaxi(char pickUpPoint, char dropPoint, int pickUpTime) {
        if(availableTaxis.size() < limitedTaxies) {
          Taxi newTaxi = new Taxi();
          newTaxi.setTaxiId(taxiIdGenerator++);
          availableTaxis.add(newTaxi);
        }
         return checkTaxi(pickUpPoint, dropPoint, pickUpTime);
    }

    private String checkTaxi(char pickUpPoint, char dropPoint, int pickUpTime) {

        // 1. check minimum distance available taxi for that place and also time matches
        // 2. If two taxis are in the same distance, the lowest earning choice

        Taxi taxiAvailable = getTaxi(pickUpPoint, pickUpTime);

        if(taxiAvailable != null) {
            taxiAvailable.setCustomerId(customerIdGenerator++);
            taxiAvailable.setPickUpLocation(pickUpPoint);
            taxiAvailable.setDropLocation(dropPoint);
            taxiAvailable.setCurrentLocation(dropPoint);
            taxiAvailable.setPickUpTime(pickUpTime);
            taxiAvailable.setDropTime(dropTimeCalculation(pickUpTime, pickUpPoint, dropPoint));
            taxiAvailable.setEarning(earningCalculation(pickUpPoint, dropPoint));
            historyOfBookedTaxi.add(new Taxi(taxiAvailable));
            return display(taxiAvailable);
        }
        else {
            return display(null);
        }

    }

    private Taxi getTaxi(char pickUpPoint, int pickUpTime) {
        int minimumDistance = Integer.MAX_VALUE;
        Taxi taxiAvailable = null;
        Taxi chosenTaxi = null;

        for (Taxi taxi : availableTaxis) {
            int distance = Math.abs(taxi.getCurrentLocation() - pickUpPoint);
            if (distance <= minimumDistance && taxi.getDropTime() <= pickUpTime) {
                if (distance < minimumDistance || chosenTaxi == null) {
                    minimumDistance = distance;
                    chosenTaxi = taxi;
                    taxiAvailable = taxi;
                } else if (distance == minimumDistance) {
                    if (taxi.getEarning() < chosenTaxi.getEarning()) {
                        chosenTaxi = taxi;
                        taxiAvailable = taxi;
                    }
                }
            }
        }
        return taxiAvailable;
    }

    private int dropTimeCalculation(int pickUpTime, char pickUpLocation, char dropLocation) {
        return Math.abs(pickUpLocation - dropLocation)+ pickUpTime;
    }

    private int earningCalculation(char pickUpLocation, char dropLocation) {
        return Math.abs(pickUpLocation - dropLocation) * EARNING_RATE;
    }

    private String display(Taxi taxiAvailable) {
        if(taxiAvailable != null) {
            return "Taxi allocated is " + taxiAvailable.getTaxiId();
        }
        else {
            return "Taxi is not allocated because it is busy";
        }
    }

    public ArrayList<Taxi> getListOfBookedTaxes() {
        return historyOfBookedTaxi;
    }
}
