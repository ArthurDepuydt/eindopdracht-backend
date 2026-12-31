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


    public ReservationExtendedMapper(CarMapper carMapper, ExtraMapper extraMapper, ReservationMapper reservationMapper,
                                     CustomerMapper customerMapper, CarMapper carMapper1, ExtraMapper extraMapper1) {
        super(carMapper, extraMapper);
        this.reservationMapper = reservationMapper;
        this.customerMapper = customerMapper;
        this.carMapper = carMapper1;
        this.extraMapper = extraMapper1;
    }

    public Reservation toEntity(ReservationExtendedRequestDTO reservationExtendedRequestDTO){
        Reservation reservation = reservationMapper.toEntity(reservationExtendedRequestDTO);

        reservation.setStatus(reservationExtendedRequestDTO.getStatus());

        return reservation;
    }

    @Override
    public ReservationExtendedResponseDTO toDTO(Reservation reservation){
        ReservationExtendedResponseDTO reservationExtendedResponseDTO = new ReservationExtendedResponseDTO();

        reservationExtendedResponseDTO.setEndDate(reservation.getEndDate());
        reservationExtendedResponseDTO.setStartDate(reservation.getStartDate());
        reservationExtendedResponseDTO.setId(reservation.getId());
        reservationExtendedResponseDTO.setStatus(reservation.getStatus());
        reservationExtendedResponseDTO.setTotalPrice(reservation.getTotalPrice());

        reservationExtendedResponseDTO.setCustomer(customerMapper.toDTO(reservation.getCustomer()));
        reservationExtendedResponseDTO.setCar(carMapper.toDTO(reservation.getCar()));

        Set<Extra> extras = reservation.getExtras();
        List<ExtraResponseDTO> extraResponseDTOS = extras.stream().map(extraMapper::toDTO).toList();

        reservationExtendedResponseDTO.setExtras(extraResponseDTOS);

        return reservationExtendedResponseDTO;
    }

}
