package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Car;
import nl.novi.eindopdrachtbackend.entities.Extra;
import nl.novi.eindopdrachtbackend.entities.Maintenance;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.exceptions.BadRequestException;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.ReservationMapper;
import nl.novi.eindopdrachtbackend.repositories.CarRepository;
import nl.novi.eindopdrachtbackend.repositories.ExtraRepository;
import nl.novi.eindopdrachtbackend.repositories.MaintenanceRepository;
import nl.novi.eindopdrachtbackend.repositories.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;


@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final ExtraRepository extraRepository;
    private final ReservationMapper reservationMapper;
    private final CarRepository carRepository;

    public ReservationService(ReservationRepository reservationRepository, MaintenanceRepository maintenanceRepository,
                              ExtraRepository extraRepository, ReservationMapper reservationMapper, CarRepository carRepository) {
        this.reservationRepository = reservationRepository;
        this.maintenanceRepository = maintenanceRepository;
        this.extraRepository = extraRepository;
        this.reservationMapper = reservationMapper;
        this.carRepository = carRepository;
    }

    public ReservationResponseDTO getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Reservering " + id + " niet gevonden."));

        return reservationMapper.toDTO(reservation);
    }

    public List<ReservationResponseDTO> getReservations(Long carId, ReservationStatus reservationStatus) {
        List<Reservation> reservations = reservationRepository.findAll();

        if (carId != null){
            reservations = getReservationsByCarId(carId, reservations);
        }

        if (reservationStatus != null){
            reservations = getReservationsByStatus(reservationStatus, reservations);
        }

        return reservations.stream().map(reservationMapper::toDTO).toList();
    }

    public List<Reservation> getReservationsByCarId(Long carId, List<Reservation> reservations){
        List<Reservation> newReservationsList = new ArrayList<>();

        for (Reservation reservation : reservations){
            if (reservation.getCar().getId().equals(carId)){
                newReservationsList.add(reservation);
            }
        }

        return newReservationsList;
    }

    public List<Reservation> getReservationsByStatus(ReservationStatus reservationStatus, List<Reservation> reservations){
        List<Reservation> newReservationsList = new ArrayList<>();

        for (Reservation reservation : reservations){
            if (reservation.getStatus().equals(reservationStatus)){
                newReservationsList.add(reservation);
            }
        }

        return newReservationsList;
    }

    public double calculateNewPrice(double pricePerDayCar, int amountOfDays, Set<Extra> extras){
        double newPrice = pricePerDayCar * amountOfDays;
        double priceToAddForExtras = 0;

        if (extras != null && !extras.isEmpty()){
            double priceOfExtras = 0;
            for (Extra extra : extras){
                priceOfExtras += extra.getPricePerDay();
            }
            priceToAddForExtras = priceOfExtras * amountOfDays;
        }

        return newPrice + priceToAddForExtras;
    }

    public int calculateDays(LocalDate startDate, LocalDate endDate){
        return (int) ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    public ReservationResponseDTO createReservation(ReservationRequestDTO reservationRequestDTO){
        if (reservationRequestDTO.getStartDate().isAfter(reservationRequestDTO.getEndDate())){
            throw new BadRequestException("De startdatum mag niet na de einddatum liggen.");
        }

        Car car = carRepository.findById(reservationRequestDTO.getCar()).orElseThrow(
                () -> new ResourceNotFoundException("Wagen " + reservationRequestDTO.getCar() + " niet gevonden."));

        List<Reservation> reservations = reservationRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot(reservationRequestDTO.getCar(),
                        reservationRequestDTO.getEndDate(), reservationRequestDTO.getStartDate(), ReservationStatus.CANCELLED );

        if (!reservations.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Reservering overlapt met volgende reserveringen: ");
            for (Reservation reservation : reservations){
                stringBuilder.append(reservation.getStartDate() + " tot " + reservation.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        List<Maintenance> maintenances = maintenanceRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(reservationRequestDTO.getCar(),
                        reservationRequestDTO.getEndDate(), reservationRequestDTO.getStartDate());

        if (!maintenances.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Reservering overlapt met volgende onderhoudsperiodes: ");
            for (Maintenance maintenance : maintenances){
                stringBuilder.append(maintenance.getStartDate() + " tot " + maintenance.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        Set<Extra> extrasForReservation = new HashSet<>();

        if (reservationRequestDTO.getExtras() != null){
            for (Long extra : reservationRequestDTO.getExtras()){
                Extra extraForReservation = extraRepository.findById(extra).orElseThrow(
                        () -> new ResourceNotFoundException("Extra " + extra + " niet gevonden."));

                extrasForReservation.add(extraForReservation);
            }
        }

        Reservation reservation = reservationMapper.toEntity(reservationRequestDTO);

        reservation.setCar(car);
        reservation.setExtras(extrasForReservation);
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setTotalPrice(calculateNewPrice(car.getPricePerDay(), calculateDays(reservationRequestDTO.getStartDate(),
                reservationRequestDTO.getEndDate()), extrasForReservation));

        return reservationMapper.toDTO(reservationRepository.save(reservation));
    }

    public ReservationResponseDTO updateReservation(Long id, ReservationRequestDTO reservationRequestDTO){
        if (reservationRequestDTO.getStartDate().isAfter(reservationRequestDTO.getEndDate())){
            throw new BadRequestException("De startdatum mag niet na de einddatum liggen.");
        }

        Reservation reservation = reservationRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Reservering " + id + " niet gevonden."));

        Car car = carRepository.findById(reservationRequestDTO.getCar()).orElseThrow(
                () -> new ResourceNotFoundException("Wagen " + reservationRequestDTO.getCar() + " niet gevonden."));

        List<Reservation> reservations = reservationRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNotAndIdNot(reservationRequestDTO.getCar(),
                        reservationRequestDTO.getEndDate(), reservationRequestDTO.getStartDate(), ReservationStatus.CANCELLED, id);

        if (!reservations.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Reservering overlapt met volgende reserveringen: ");
            for (Reservation reservationItem : reservations){
                stringBuilder.append(reservationItem.getStartDate() + " tot " + reservationItem.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        List<Maintenance> maintenances = maintenanceRepository
                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(reservationRequestDTO.getCar(),
                        reservationRequestDTO.getEndDate(), reservationRequestDTO.getStartDate());

        if (!maintenances.isEmpty()){
            StringBuilder stringBuilder = new StringBuilder("Reservering overlapt met volgende onderhoudsperiodes: ");
            for (Maintenance maintenance : maintenances){
                stringBuilder.append(maintenance.getStartDate() + " tot " + maintenance.getEndDate() + "; ");
            }
            throw new ConflictException(stringBuilder.toString());
        }

        Set<Extra> extrasForReservation = new HashSet<>();

        if (reservationRequestDTO.getExtras() != null){
            for (Long extra : reservationRequestDTO.getExtras()){
                Extra extraForReservation = extraRepository.findById(extra).orElseThrow(
                        () -> new ResourceNotFoundException("Extra " + extra + " niet gevonden."));

                extrasForReservation.add(extraForReservation);
            }
        }

        reservation.setEndDate(reservationRequestDTO.getEndDate());
        reservation.setStartDate(reservationRequestDTO.getStartDate());
        reservation.setCar(car);
        reservation.setExtras(extrasForReservation);
        reservation.setTotalPrice(calculateNewPrice(car.getPricePerDay(), calculateDays(reservationRequestDTO.getStartDate(),
                reservationRequestDTO.getEndDate()), extrasForReservation));

        return reservationMapper.toDTO(reservationRepository.save(reservation));

    }

    public void deleteReservation(Long id){
        Optional<Reservation> reservation = reservationRepository.findById(id);

        if (reservation.isPresent()){
            reservation.get().setCustomer(null);
            reservation.get().setExtras(null);
            reservation.get().setCar(null);

            reservationRepository.delete(reservation.get());
        }
    }

}
