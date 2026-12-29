package nl.novi.eindopdrachtbackend.repositories;

import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCustomer_Id(Long customerId);

    List<Reservation> findByCar_Id(Long carId);
    List<Reservation> findByStatus(ReservationStatus status);
    List<Reservation> findByStatusAndCar_Id(ReservationStatus status, Long carId);

    List<Reservation> findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot(Long carId, LocalDate newEnd, LocalDate newStart, ReservationStatus status);

    boolean existsByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot(Long carId, LocalDate newEnd, LocalDate newStart, ReservationStatus status);

    List<Reservation> findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNotAndIdNot(Long carId, LocalDate newEnd, LocalDate newStart, ReservationStatus status, Long id);

}
