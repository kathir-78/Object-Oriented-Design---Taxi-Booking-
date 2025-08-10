package main;

import java.util.ArrayList;
import java.util.Comparator;

public class DisplayBooking {

    public static void displayTaxi(ArrayList<Taxi> listOfBookedTaxes) {
        if(listOfBookedTaxes.isEmpty()) {
            System.out.println("No Taxes are booked");
        }
        else {

            listOfBookedTaxes.sort(Comparator.comparingInt(Taxi::getTaxiId));

            System.out.println("main.Taxi ID   Customer Id   From   To   PickUp   Drop   Earning");
            System.out.println("----------------------------------------------------------------");

            for(Taxi bookedTaxi: listOfBookedTaxes) {
                System.out.println(DisplayFormat(bookedTaxi));
            }
            System.out.println("----------------------------------------------------------------");
        }
    }

    private static String DisplayFormat( Taxi taxi) {
        return String.format("%d      %d      %c      %c      %dhr      %dhr      ₹%d",
                taxi.getTaxiId(),
                taxi.getCustomerId(),
                taxi.getPickUpLocation(),
                taxi.getDropLocation(),
                taxi.getPickUpTime(),
                taxi.getDropTime(),
                taxi.getEarning()
        );
    }

}
