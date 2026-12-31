package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class ReservationMapper {

    private final CarMapper carMapper;
    private final ExtraMapper extraMapper;

    public ReservationMapper(CarMapper carMapper, ExtraMapper extraMapper) {
        this.carMapper = carMapper;
        this.extraMapper = extraMapper;
    }

    public Reservation toEntity(ReservationRequestDTO reservationRequestDTO){
        Reservation reservation = new Reservation();

        reservation.setEndDate(reservationRequestDTO.getEndDate());
        reservation.setStartDate(reservationRequestDTO.getStartDate());

        return  reservation;
    }

    public ReservationResponseDTO toDTO(Reservation reservation){
        ReservationResponseDTO reservationResponseDTO = new ReservationResponseDTO();

        reservationResponseDTO.setEndDate(reservation.getEndDate());
        reservationResponseDTO.setStartDate(reservation.getStartDate());
        reservationResponseDTO.setId(reservation.getId());
        reservationResponseDTO.setCar(carMapper.toDTO(reservation.getCar()));
        reservationResponseDTO.setExtras(reservation.getExtras().stream().map(extraMapper::toDTO).toList());
        reservationResponseDTO.setStatus(reservation.getStatus());
        reservationResponseDTO.setTotalPrice(reservation.getTotalPrice());

        return reservationResponseDTO;
    }
}
