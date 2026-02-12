package kz.aitu.airline.dto;

public class BookingDTO {
    private Long id;
    private String bookingCode;

    private Long passengerId;
    private Long flightId;

    public BookingDTO() {}

    public BookingDTO(Long id, String bookingCode, Long passengerId, Long flightId) {
        this.id = id;
        this.bookingCode = bookingCode;
        this.passengerId = passengerId;
        this.flightId = flightId;
    }

    public Long getId() { return id; }
    public String getBookingCode() { return bookingCode; }
    public Long getPassengerId() { return passengerId; }
    public Long getFlightId() { return flightId; }

    public void setId(Long id) { this.id = id; }
    public void setBookingCode(String bookingCode) { this.bookingCode = bookingCode; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }
}
