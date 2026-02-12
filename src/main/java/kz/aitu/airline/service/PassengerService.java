package kz.aitu.airline.service;

import kz.aitu.airline.dto.PassengerDTO;


import java.util.List;

public interface PassengerService {
    List<PassengerDTO> getAll();
    PassengerDTO getById(Long id);
    PassengerDTO create(PassengerDTO dto);
    PassengerDTO update(Long id, PassengerDTO dto);
    void delete(Long id);
}
