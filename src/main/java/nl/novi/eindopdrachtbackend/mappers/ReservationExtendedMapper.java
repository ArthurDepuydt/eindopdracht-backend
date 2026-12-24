package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationExtendedRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationExtendedResponseDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Extra;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class ReservationExtendedMapper extends ReservationMapper{

    private final ReservationMapper reservationMapper;
    private final CustomerMapper customerMapper;
    private final CarMapper carMapper;
    private final ExtraMapper extraMapper;

    public ReservationExtendedMapper(ReservationMapper reservationMapper, CustomerMapper customerMapper, CarMapper carMapper, ExtraMapper extraMapper) {
        this.reservationMapper = reservationMapper;
        this.customerMapper = customerMapper;
        this.carMapper = carMapper;
        this.extraMapper = extraMapper;
    }

    public Reservation toEntity(ReservationExtendedRequestDTO reservationExtendedRequestDTO){
        Reservation reservation = reservationMapper.toEntity(reservationExtendedRequestDTO);

        reservation.setStatus(reservationExtendedRequestDTO.getStatus());

        return reservation;
    }

    @Override
    public ReservationExtendedResponseDTO toDto(Reservation reservation){
        ReservationExtendedResponseDTO reservationExtendedResponseDTO = new ReservationExtendedResponseDTO();

        reservationExtendedResponseDTO.setEndDate(reservation.getEndDate());
        reservationExtendedResponseDTO.setStartDate(reservation.getStartDate());
        reservationExtendedResponseDTO.setId(reservation.getId());
        reservationExtendedResponseDTO.setStatus(reservation.getStatus());

        reservationExtendedResponseDTO.setCustomer(customerMapper.toDto(reservation.getCustomer()));
        reservationExtendedResponseDTO.setCar(carMapper.toDTO(reservation.getCar()));

        Set<Extra> extras = reservation.getExtras();
        List<ExtraResponseDTO> extraResponseDTOS = extras.stream().map(extraMapper::toDto).toList();

        reservationExtendedResponseDTO.setExtras(extraResponseDTOS);

        return reservationExtendedResponseDTO;
    }

}
