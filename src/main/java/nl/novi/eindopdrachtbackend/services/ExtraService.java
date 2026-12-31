package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.extra.ExtraRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Extra;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.ExtraMapper;
import nl.novi.eindopdrachtbackend.repositories.ExtraRepository;
import nl.novi.eindopdrachtbackend.repositories.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ExtraService {

    private final ExtraRepository extraRepository;
    private final ReservationRepository reservationRepository;
    private final ExtraMapper extraMapper;

    public ExtraService(ExtraRepository extraRepository, ReservationRepository reservationRepository, ExtraMapper extraMapper) {
        this.extraRepository = extraRepository;
        this.reservationRepository = reservationRepository;
        this.extraMapper = extraMapper;
    }

    public Extra checkIfExtraExists(Long id){
        return extraRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Extra " + id + " niet gevonden."));
    }


    public ExtraResponseDTO getExtraById(Long id) {
        Extra extra = checkIfExtraExists(id);

        return extraMapper.toDTO(extra);
    }

    public List<ExtraResponseDTO> getAllExtras() {
        List<Extra> categories = extraRepository.findAll();

        return categories.stream().map(extraMapper::toDTO).toList();
    }

    public ExtraResponseDTO createExtra(ExtraRequestDTO extraRequestDTO) {
        Extra extra = extraMapper.toEntity(extraRequestDTO);

        return extraMapper.toDTO(extraRepository.save(extra));
    }

    public ExtraResponseDTO updateExtra(Long id, ExtraRequestDTO extraRequestDTO) {
        Extra extra = checkIfExtraExists(id);

        extra.setDescription(extraRequestDTO.getDescription());
        extra.setName(extraRequestDTO.getName());
        extra.setPricePerDay(extraRequestDTO.getPricePerDay());

        return extraMapper.toDTO(extraRepository.save(extra));
    }


    public void deleteExtra(Long id) {
        Optional<Extra> optionalExtra = extraRepository.findById(id);

        if (optionalExtra.isPresent()){
            List<Long> idOfActiveReservations = new ArrayList<>();
            Extra extra = optionalExtra.get();

            for (Reservation reservation : reservationRepository.findByExtras_Id(id)){
                if (!reservation.getStatus().equals(ReservationStatus.CANCELLED)){
                    idOfActiveReservations.add(reservation.getId());
                }
            }

            if (idOfActiveReservations.isEmpty()){
                for (Reservation reservation : extra.getReservations()){
                    Set<Extra> oldExtras = reservation.getExtras();
                    oldExtras.remove(extra);
                    reservation.setExtras(oldExtras);
                    reservationRepository.save(reservation);
                }
                extraRepository.deleteById(id);
            }

            else{
                throw new ConflictException("Je kunt deze extra niet verwijderen zolang er nog actieve reserveringen " +
                        "aan gekoppeld zijn. Momenteel zijn er " + idOfActiveReservations.size() + " reserveringen gekoppeld" +
                        " met id " + idOfActiveReservations + "." );
            }
        }
    }

}
