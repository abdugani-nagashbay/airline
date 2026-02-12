package kz.aitu.airline.service.impl;

import kz.aitu.airline.exception.EntityNotFoundException;

import kz.aitu.airline.dto.FlightDTO;
import kz.aitu.airline.model.Flight;
import kz.aitu.airline.repository.FlightRepository;
import kz.aitu.airline.service.FlightService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;

    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    private FlightDTO toDTO(Flight f) {
        return new FlightDTO(f.getId(), f.getDepartureCity(), f.getArrivalCity(), f.getDepartureTime());
    }

    @Override
    public List<FlightDTO> getAll() {
        return flightRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public FlightDTO getById(Long id) {
        Flight f = flightRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Flight not found with id: " + id));
        return toDTO(f);
    }

    @Override
    public FlightDTO create(FlightDTO dto) {
        Flight f = new Flight();
        f.setDepartureCity(dto.getDepartureCity());
        f.setArrivalCity(dto.getArrivalCity());
        f.setDepartureTime(dto.getDepartureTime());
        return toDTO(flightRepository.save(f));
    }

    @Override
    public FlightDTO update(Long id, FlightDTO dto) {
        Flight f = flightRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Flight not found with id: " + id));

        f.setDepartureCity(dto.getDepartureCity());
        f.setArrivalCity(dto.getArrivalCity());
        f.setDepartureTime(dto.getDepartureTime());

        return toDTO(flightRepository.save(f));
    }

    @Override
    public void delete(Long id) {
        if (!flightRepository.existsById(id)) {
            throw new EntityNotFoundException("Flight not found with id: " + id);
        }
        flightRepository.deleteById(id);
    }
}
