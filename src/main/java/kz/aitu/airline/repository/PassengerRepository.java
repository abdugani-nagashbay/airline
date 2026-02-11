package kz.aitu.airline.repository;

import kz.aitu.airline.model.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    List<Passenger> findByLastName(String lastName);

    List<Passenger> findByEmail(String email);

}
