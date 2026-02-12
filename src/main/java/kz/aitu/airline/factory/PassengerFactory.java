package kz.aitu.airline.factory;

import kz.aitu.airline.model.Passenger;

public class PassengerFactory {

    private PassengerFactory() {}

    public static Passenger create(String firstName, String lastName, String email) {
        Passenger p = new Passenger();
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setEmail(email);
        return p;
    }
}
