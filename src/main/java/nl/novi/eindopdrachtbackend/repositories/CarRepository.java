package nl.novi.eindopdrachtbackend.repositories;

import nl.novi.eindopdrachtbackend.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByCategory_Id(Long categoryId);

    List<Car> findByYearOfConstructionBetween(Integer startYear, Integer endYear);

    List<Car> findByYearOfConstructionBetweenAndCategory_Id(Integer startYear, Integer endYear, Long categoryId );
}
