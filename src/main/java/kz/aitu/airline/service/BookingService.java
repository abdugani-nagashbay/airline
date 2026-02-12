package kz.aitu.airline.service;

import kz.aitu.airline.dto.BookingDTO;


import java.util.List;

public interface BookingService {
    List<BookingDTO> getAll();
    BookingDTO getById(Long id);
    BookingDTO create(BookingDTO dto);   // dto ішінде passengerId, flightId келеді
    void delete(Long id);
}
