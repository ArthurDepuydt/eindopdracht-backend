package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Car;
import nl.novi.eindopdrachtbackend.entities.Category;
import nl.novi.eindopdrachtbackend.entities.Maintenance;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.exceptions.BadRequestException;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.ReservationMapper;
import nl.novi.eindopdrachtbackend.repositories.CarRepository;
import nl.novi.eindopdrachtbackend.repositories.ReservationRepository;

import java.util.ArrayList;
import java.util.List;


public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final CarRepository carRepository;

    public ReservationService(ReservationRepository reservationRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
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

//        List<Reservation> reservations = reservationRepository
//                .findByCar_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndStatusNot(maintenanceRequestDTO.getCar(),
//                        maintenanceRequestDTO.getEndDate(), maintenanceRequestDTO.getStartDate(), ReservationStatus.CANCELLED );
//
//        if (!reservations.isEmpty()){
//            StringBuilder stringBuilder = new StringBuilder("Onderhoud overlapt met volgende reserveringen: ");
//            for (Reservation reservation : reservations){
//                stringBuilder.append(reservation.getStartDate() + " tot " + reservation.getEndDate() + "; ");
//            }
//            throw new ConflictException(stringBuilder.toString());
//        }
//
//        Maintenance maintenance = maintenanceMapper.toEntity(maintenanceRequestDTO);
//
//        maintenance.setCar(car);
//
//        return maintenanceMapper.toDTO(maintenanceRepository.save(maintenance));
    }
}
