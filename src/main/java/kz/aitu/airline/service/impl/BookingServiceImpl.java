package kz.aitu.airline.service.impl;

import kz.aitu.airline.exception.EntityNotFoundException;

import kz.aitu.airline.dto.BookingDTO;
import kz.aitu.airline.factory.BookingFactory;
import kz.aitu.airline.model.Booking;
import kz.aitu.airline.model.Flight;
import kz.aitu.airline.model.Passenger;
import kz.aitu.airline.repository.BookingRepository;
import kz.aitu.airline.repository.FlightRepository;
import kz.aitu.airline.repository.PassengerRepository;
import kz.aitu.airline.service.BookingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final FlightRepository flightRepository;

    public BookingServiceImpl(BookingRepository bookingRepository,
                              PassengerRepository passengerRepository,
                              FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.flightRepository = flightRepository;
    }

    private BookingDTO toDTO(Booking b) {
        Long passengerId = (b.getPassenger() != null) ? b.getPassenger().getId() : null;
        Long flightId = (b.getFlight() != null) ? b.getFlight().getId() : null;
        return new BookingDTO(b.getId(), b.getBookingCode(), passengerId, flightId);
    }

    @Override
    public List<BookingDTO> getAll() {
        return bookingRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public BookingDTO getById(Long id) {
        Booking b = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found with id: " + id));
        return toDTO(b);
    }

    @Override
    public BookingDTO create(BookingDTO dto) {
        Passenger p = passengerRepository.findById(dto.getPassengerId())
                .orElseThrow(() -> new EntityNotFoundException("Passenger not found with id: " + dto.getPassengerId()));

        Flight f = flightRepository.findById(dto.getFlightId())
                .orElseThrow(() -> new EntityNotFoundException("Flight not found with id: " + dto.getFlightId()));

        Booking b = BookingFactory.create(p, f);
        return toDTO(bookingRepository.save(b));
    }

    @Override
    public void delete(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new EntityNotFoundException("Booking not found with id: " + id);
        }
        bookingRepository.deleteById(id);
    }
}
