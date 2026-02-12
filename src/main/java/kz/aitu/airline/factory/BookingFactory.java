package kz.aitu.airline.factory;

import kz.aitu.airline.model.Booking;
import kz.aitu.airline.model.Flight;
import kz.aitu.airline.model.Passenger;

import java.util.UUID;

public class BookingFactory {

    private BookingFactory() {}

    public static Booking create(Passenger passenger, Flight flight) {
        Booking b = new Booking();
        b.setBookingCode("B-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        b.setPassenger(passenger);
        b.setFlight(flight);
        return b;
    }
}
