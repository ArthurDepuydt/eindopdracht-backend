package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class ReservationMapper {

    public Reservation toEntity(ReservationRequestDTO reservationRequestDTO){
        Reservation reservation = new Reservation();

        reservation.setEndDate(reservationRequestDTO.getEndDate());
        reservation.setStartDate(reservationRequestDTO.getStartDate());

        return  reservation;
    }

    public ReservationResponseDTO toDto(Reservation reservation){
        ReservationResponseDTO reservationResponseDTO = new ReservationResponseDTO();

        reservationResponseDTO.setEndDate(reservation.getEndDate());
        reservationResponseDTO.setStartDate(reservation.getStartDate());
        reservationResponseDTO.setId(reservation.getId());

        return reservationResponseDTO;
    }
}
