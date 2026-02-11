package kz.aitu.airline.model;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookingCode;

    @ManyToOne
    private Passenger passenger;

    @ManyToOne
    private Flight flight;

    public Booking() {}

    public Booking(String bookingCode, Passenger passenger, Flight flight) {
        this.bookingCode = bookingCode;
        this.passenger = passenger;
        this.flight = flight;
    }

    public Long getId() { return id; }
    public String getBookingCode() { return bookingCode; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }

    public void setId(Long id) { this.id = id; }
    public void setBookingCode(String bookingCode) { this.bookingCode = bookingCode; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public void setFlight(Flight flight) { this.flight = flight; }
}
