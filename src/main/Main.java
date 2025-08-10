package main;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Booking taxiBooking = new Booking();
        Scanner input = new Scanner(System.in);
        boolean flag = false;

        while(true) {

            System.out.println("1.Click for the taxi allocation\n2.Display Taxes\n3.exit");
            int userChoice = input.nextInt();

            switch(userChoice) {
                case 1:
                    System.out.println("Enter the pickUpLocation:");
                    char pickUpLocation = input.next().toUpperCase().charAt(0);
                    System.out.println("Enter the dropLocation: ");
                    char dropLocation = input.next().toUpperCase().charAt(0);
                    System.out.println("Enter the pickUpTime:");
                    int pickUpTime = input.nextInt();
                    System.out.println(taxiBooking.bookTaxi(pickUpLocation, dropLocation, pickUpTime));
                    break;

                case 2:
                    DisplayBooking.displayTaxi(taxiBooking.getListOfBookedTaxes());
                    break;

                case 3:
                    flag = true;
                    break;
            }
            if(flag) break;
        }
    }
}