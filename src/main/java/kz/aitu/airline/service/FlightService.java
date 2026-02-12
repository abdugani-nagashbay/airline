package kz.aitu.airline.service;


import kz.aitu.airline.dto.FlightDTO;

import java.util.List;

public interface FlightService {
    List<FlightDTO> getAll();
    FlightDTO getById(Long id);
    FlightDTO create(FlightDTO dto);
    FlightDTO update(Long id, FlightDTO dto);
    void delete(Long id);
}
