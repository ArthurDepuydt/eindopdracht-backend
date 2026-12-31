package nl.novi.eindopdrachtbackend.services;


import nl.novi.eindopdrachtbackend.dtos.maintenance.MaintenanceRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.maintenance.MaintenanceResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Car;
import nl.novi.eindopdrachtbackend.entities.Maintenance;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.exceptions.BadRequestException;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.MaintenanceMapper;
import nl.novi.eindopdrachtbackend.repositories.CarRepository;
import nl.novi.eindopdrachtbackend.repositories.MaintenanceRepository;
import nl.novi.eindopdrachtbackend.repositories.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceService(MaintenanceRepository maintenanceRepository, ReservationRepository reservationRepository,
                              CarRepository carRepository, MaintenanceMapper maintenanceMapper) {
        this.maintenanceRepository = maintenanceRepository;
        this.reservationRepository = reservationRepository;
        this.carRepository = carRepository;
        this.maintenanceMapper = maintenanceMapper;
    }

    public MaintenanceResponseDTO getMaintenanceById(Long id) {
        Maintenance maintenance = maintenanceRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Onderhoud " + id + " niet gevonden."));

        return maintenanceMapper.toDTO(maintenance);
    }

    public List<MaintenanceResponseDTO> getAllMaintenances() {
        List<Maintenance> maintenances = maintenanceRepository.findAll();

        return maintenances.stream().map(maintenanceMapper::toDTO).toList();
    }

    public MaintenanceResponseDTO createMaintenance(MaintenanceRequestDTO maintenanceRequestDTO) {
        if (maintenanceRequestDTO.getStartDate().isAfter(maintenanceRequestDTO.getEndDate())){
            throw new BadRequestException("De startdatum mag niet na de einddatum liggen.");
        }

        Car car = carRepository.findById(maintenanceRequestDTO.getCar()).orElseThrow(
                () -> new ResourceNotFoundException("Wagen " + maintenanceRequestDTO.getCar() + " niet gevonden."));

        List<Reservation> reservations = reservationRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot(maintenanceRequestDTO.getCar(),
                        maintenanceRequestDTO.getEndDate(), maintenanceRequestDTO.getStartDate(), ReservationStatus.CANCELLED );

        if (!reservations.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Onderhoud overlapt met volgende reserveringen: ");
            for (Reservation reservation : reservations){
               stringBuilder.append(reservation.getStartDate() + " tot " + reservation.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        List<Maintenance> maintenances = maintenanceRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(maintenanceRequestDTO.getCar(),
                        maintenanceRequestDTO.getEndDate(), maintenanceRequestDTO.getStartDate());

        if (!maintenances.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Onderhoud overlapt met volgende onderhoudsperiodes: ");
            for (Maintenance maintenance : maintenances){
                stringBuilder.append(maintenance.getStartDate() + " tot " + maintenance.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        Maintenance maintenance = maintenanceMapper.toEntity(maintenanceRequestDTO);

        maintenance.setCar(car);

        return maintenanceMapper.toDTO(maintenanceRepository.save(maintenance));
    }

    public MaintenanceResponseDTO updateMaintenance(Long id, MaintenanceRequestDTO maintenanceRequestDTO) {
        Maintenance maintenance = maintenanceRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Onderhoud " + id + " niet gevonden."));

        if (maintenanceRequestDTO.getStartDate().isAfter(maintenanceRequestDTO.getEndDate())){
            throw new BadRequestException("De startdatum mag niet na de einddatum liggen.");
        }

        Car car = carRepository.findById(maintenanceRequestDTO.getCar()).orElseThrow(
                () -> new ResourceNotFoundException("Wagen " + maintenanceRequestDTO.getCar() + " niet gevonden."));

        List<Reservation> reservations = reservationRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot(maintenanceRequestDTO.getCar(),
                        maintenanceRequestDTO.getEndDate(), maintenanceRequestDTO.getStartDate(), ReservationStatus.CANCELLED);

        if (!reservations.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Nieuwe datums overlappen met volgende reserveringen: ");
            for (Reservation reservation : reservations){
                stringBuilder.append(reservation.getStartDate() + " tot " + reservation.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        List<Maintenance> maintenances = maintenanceRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndIdNot(maintenanceRequestDTO.getCar(),
                        maintenanceRequestDTO.getEndDate(), maintenanceRequestDTO.getStartDate(), id);

        if (!maintenances.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Onderhoud overlapt met volgende onderhoudsperiodes: ");
            for (Maintenance maintenanceItem : maintenances){
                stringBuilder.append(maintenanceItem.getStartDate() + " tot " + maintenanceItem.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        maintenance.setStartDate(maintenanceRequestDTO.getStartDate());
        maintenance.setEndDate(maintenanceRequestDTO.getEndDate());
        maintenance.setDescription(maintenanceRequestDTO.getDescription());
        maintenance.setCar(car);

        return maintenanceMapper.toDTO(maintenanceRepository.save(maintenance));
    }

    public void deleteMaintenance(Long id) {
        Optional<Maintenance> optionalMaintenance = maintenanceRepository.findById(id);

        if (optionalMaintenance.isPresent()){
            maintenanceRepository.deleteById(id);
        }
    }

}
