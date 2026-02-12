package kz.aitu.airline.service.impl;

import kz.aitu.airline.exception.EntityNotFoundException;

import kz.aitu.airline.dto.PassengerDTO;
import kz.aitu.airline.factory.PassengerFactory;
import kz.aitu.airline.model.Passenger;
import kz.aitu.airline.repository.PassengerRepository;
import kz.aitu.airline.service.PassengerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerServiceImpl implements PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerServiceImpl(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    private PassengerDTO toDTO(Passenger p) {
        return new PassengerDTO(p.getId(), p.getFirstName(), p.getLastName(), p.getEmail());
    }

    @Override
    public List<PassengerDTO> getAll() {
        // Lambda + Stream (100% үшін керек)
        return passengerRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public PassengerDTO getById(Long id) {
        Passenger p = passengerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Passenger not found with id: " + id));
        return toDTO(p);
    }

    @Override
    public PassengerDTO create(PassengerDTO dto) {
        Passenger p = PassengerFactory.create(dto.getFirstName(), dto.getLastName(), dto.getEmail());
        Passenger saved = passengerRepository.save(p);
        return toDTO(saved);
    }

    @Override
    public PassengerDTO update(Long id, PassengerDTO dto) {
        Passenger p = passengerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Passenger not found with id: " + id));

        p.setFirstName(dto.getFirstName());
        p.setLastName(dto.getLastName());
        p.setEmail(dto.getEmail());

        return toDTO(passengerRepository.save(p));
    }

    @Override
    public void delete(Long id) {
        if (!passengerRepository.existsById(id)) {
            throw new EntityNotFoundException("Passenger not found with id: " + id);
        }
        passengerRepository.deleteById(id);
    }
}
