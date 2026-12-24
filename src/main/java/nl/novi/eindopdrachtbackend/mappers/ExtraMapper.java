package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.extra.ExtraRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Extra;
import org.springframework.stereotype.Component;

@Component
public class ExtraMapper {

    public Extra toEntity(ExtraRequestDTO extraRequestDTO){
        Extra extra = new Extra();

        extra.setDescription(extraRequestDTO.getDescription());
        extra.setName(extraRequestDTO.getName());
        extra.setPricePerDay(extraRequestDTO.getPricePerDay());

        return  extra;
    }

    public ExtraResponseDTO toDto(Extra extra){
        ExtraResponseDTO extraResponseDTO = new ExtraResponseDTO();

        extraResponseDTO.setDescription(extra.getDescription());
        extraResponseDTO.setName(extra.getName());
        extraResponseDTO.setPricePerDay(extra.getPricePerDay());
        extraResponseDTO.setId(extra.getId());

        return extraResponseDTO;
    }
}
