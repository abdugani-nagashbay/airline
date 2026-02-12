package kz.aitu.airline.controller;

import kz.aitu.airline.model.Passenger;
import kz.aitu.airline.repository.PassengerRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/passengers")
public class PassengerController {

    private final PassengerRepository passengerRepository;

    public PassengerController(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    @GetMapping
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    @PostMapping
    public Passenger createPassenger(@Valid @RequestBody Passenger passenger) {

        if (passenger.getFirstName() == null || passenger.getFirstName().isBlank()) {
            throw new RuntimeException("FIRST NAME EMPTY");
        }

        return passengerRepository.save(passenger);
    }
}

