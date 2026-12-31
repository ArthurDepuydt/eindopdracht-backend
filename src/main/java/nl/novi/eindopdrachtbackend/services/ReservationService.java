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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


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
                () -> new ResourceNotFoundException("Reservatie " + id + " niet gevonden."));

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

        for (Long extra : reservationRequestDTO.getExtras()){
            Extra extraForReservation = extraRepository.findById(extra).orElseThrow(
                    () -> new ResourceNotFoundException("Extra " + extra + " niet gevonden."));

            extrasForReservation.add(extraForReservation);
        }

        Reservation reservation = reservationMapper.toEntity(reservationRequestDTO);

        reservation.setCar(car);
        reservation.setExtras(extrasForReservation);
        reservation.setStatus(ReservationStatus.PENDING);


        return reservationMapper.toDTO(reservationRepository.save(reservation));

    }
}
