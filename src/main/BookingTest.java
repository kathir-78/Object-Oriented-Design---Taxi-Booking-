package main;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    public void testBookTaxiSuccess() {
        Booking taxiBooking = new Booking();
        String result = taxiBooking.bookTaxi('A', 'B', 15);
        assertEquals("Taxi allocated is 1", result, "Booking should succeed with valid input");
    }
}