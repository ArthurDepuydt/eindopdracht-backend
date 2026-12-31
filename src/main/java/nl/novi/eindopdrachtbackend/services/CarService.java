package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.car.CarRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Car;
import nl.novi.eindopdrachtbackend.entities.Category;
import nl.novi.eindopdrachtbackend.entities.Maintenance;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.exceptions.BadRequestException;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.CarMapper;
import nl.novi.eindopdrachtbackend.repositories.CarRepository;
import nl.novi.eindopdrachtbackend.repositories.CategoryRepository;
import nl.novi.eindopdrachtbackend.repositories.MaintenanceRepository;
import nl.novi.eindopdrachtbackend.repositories.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class CarService {

    private final CarRepository carRepository;
    private final CategoryRepository categoryRepository;
    private final ReservationRepository reservationRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final CarMapper carMapper;

    public CarService(CarRepository carRepository, CategoryRepository categoryRepository,
                      ReservationRepository reservationRepository, MaintenanceRepository maintenanceRepository,
                      CarMapper carMapper) {
        this.carRepository = carRepository;
        this.categoryRepository = categoryRepository;
        this.reservationRepository = reservationRepository;
        this.maintenanceRepository = maintenanceRepository;
        this.carMapper = carMapper;
    }

    public CarResponseDTO getCarById(Long id) {
        Car car = carRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Wagen " + id + " niet gevonden."));

        return carMapper.toDTO(car);
    }

    public List<CarResponseDTO> getCars(Long categoryId, Integer startYear, Integer endYear, LocalDate startDate, LocalDate endDate) {
        if (startYear != null && startYear < 1885){
            throw new BadRequestException("Het startjaar van de zoekopdracht moet minstens 1885 zijn.");
        }
        if (endYear != null && endYear > 2000){
            throw new BadRequestException("Het eindjaar van de zoekopdracht moet 2000 of vroeger zijn: wij verhuren enkel " +
                    "old- en youngtimers");
        }

        List<Car> cars = carRepository.findAll();

        if (categoryId != null){
            cars = getCarsByCategory(categoryId);
        }

        if (startYear != null || endYear != null){
            if (startYear == null){
                startYear = 1885;
            }
            if (endYear == null){
                endYear = 2000;
            }
            cars = getCarsByConstructionYearBetween(cars, startYear, endYear);
        }

        if (startDate == null && endDate != null){
            throw new BadRequestException("Geef de startdatum en einddatum in als je wilt filteren op beschikbaarheid.");
        }
        if (startDate != null && endDate == null){
            throw new BadRequestException("Geef startdatum en einddatum in als je wilt filteren op beschikbaarheid.");
        }

        if (startDate != null && endDate != null){
            cars = getAvailableCars(cars, startDate, endDate);
        }

        return cars.stream().map(carMapper::toDTO).toList();
    }

    public List<Car> getCarsByCategory(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Categorie " + id + " niet gevonden."));

        return carRepository.findByCategory_Id(id);
    }

    public List<Car> getCarsByConstructionYearBetween(List<Car> cars, Integer startYear, Integer endYear) {

        List<Car> carsBetweenYears = new ArrayList<>();
        for (Car car : cars){
            if (car.getYearOfConstruction() >= startYear && car.getYearOfConstruction() <= endYear){
                carsBetweenYears.add(car);
            }
        }

        return carsBetweenYears;
    }

    public List<Car> getAvailableCars(List<Car> cars, LocalDate startDate, LocalDate endDate){
        if (LocalDate.now().isAfter(startDate)){
            throw new BadRequestException("De startdatum van de zoekopdracht moet vandaag zijn of in de toekomst liggen.");
        }
        if (startDate.isAfter(endDate)){
            throw new BadRequestException("De startdatum mag niet na de einddatum liggen.");
        }

        List<Car> availableCars = new ArrayList<>();

        for (Car car : cars){
            if (!reservationRepository.existsByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot
                    (car.getId(), endDate, startDate, ReservationStatus.CANCELLED) &&
                    !maintenanceRepository.existsByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(car.getId(),
                            endDate, startDate)){
                availableCars.add(car);
            }
        }

        return availableCars;
    }

    public CarResponseDTO createCar(CarRequestDTO carRequestDTO) {
        Category category = categoryRepository.findById(carRequestDTO.getCategory()).orElseThrow(
                () -> new ResourceNotFoundException("Categorie " + carRequestDTO.getCategory() + " niet gevonden."));

        Car car = carMapper.toEntity(carRequestDTO);

        car.setCategory(category);

        return carMapper.toDTO(carRepository.save(car));
    }

    public CarResponseDTO updateCar(Long id, CarRequestDTO carRequestDTO) {
        Car car = carRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Wagen " + id + " niet gevonden."));

        Category category = categoryRepository.findById(carRequestDTO.getCategory()).orElseThrow(
                () -> new ResourceNotFoundException("Categorie " + carRequestDTO.getCategory() + " niet gevonden."));

        car.setModel(carRequestDTO.getModel());
        car.setCategory(category);
        car.setPricePerDay(carRequestDTO.getPricePerDay());
        car.setYearOfConstruction(carRequestDTO.getYearOfConstruction());
        car.setBrand(carRequestDTO.getBrand());
        car.setLicensePlate(carRequestDTO.getLicensePlate());
        car.setImage(carRequestDTO.getImage());

        return carMapper.toDTO(carRepository.save(car));
    }

    public void deleteCar(Long id) {
        Optional<Car> optionalCar = carRepository.findById(id);

        if (optionalCar.isPresent()){
            Set<Maintenance> maintenancesOfCar = optionalCar.get().getMaintenances();
            List<Reservation> reservationsOfCar = reservationRepository.findByCar_Id(id);

            for (Maintenance maintenance : maintenancesOfCar){
                maintenanceRepository.delete(maintenance);
            }

            List<Long> idOfReservations = new ArrayList<>();

            for (Reservation reservation : reservationsOfCar){
                if (reservation.getStatus() != ReservationStatus.CANCELLED){
                    idOfReservations.add(reservation.getId());
                }
            }

            if (idOfReservations.isEmpty()){
                for (Reservation reservation : reservationsOfCar){
                    reservationRepository.delete(reservation);
                }
                carRepository.deleteById(id);
            }
            else {
                throw new ConflictException("Je kunt deze wagen niet verwijderen zolang er nog reserveringen " +
                        "aan gekoppeld zijn. Momenteel zijn er " + idOfReservations.size() + " reserveringen gekoppeld" +
                        " met id " + idOfReservations + "." );
            }

        }
    }

}
