package kz.aitu.airline.dto;

import java.time.LocalDateTime;

public class FlightDTO {
    private Long id;
    private String departureCity;
    private String arrivalCity;
    private LocalDateTime departureTime;

    public FlightDTO() {}

    public FlightDTO(Long id, String departureCity, String arrivalCity, LocalDateTime departureTime) {
        this.id = id;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureTime = departureTime;
    }

    public Long getId() { return id; }
    public String getDepartureCity() { return departureCity; }
    public String getArrivalCity() { return arrivalCity; }
    public LocalDateTime getDepartureTime() { return departureTime; }

    public void setId(Long id) { this.id = id; }
    public void setDepartureCity(String departureCity) { this.departureCity = departureCity; }
    public void setArrivalCity(String arrivalCity) { this.arrivalCity = arrivalCity; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
}
