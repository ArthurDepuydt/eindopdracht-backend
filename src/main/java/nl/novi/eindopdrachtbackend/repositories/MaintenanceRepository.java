package nl.novi.eindopdrachtbackend.repositories;

import nl.novi.eindopdrachtbackend.entities.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    boolean existsByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(Long carId, LocalDate newEnd, LocalDate newStart);

}
