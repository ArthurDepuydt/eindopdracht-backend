package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.extra.ExtraRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Extra;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.ExtraMapper;
import nl.novi.eindopdrachtbackend.repositories.ExtraRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExtraService {

    private final ExtraRepository extraRepository;
    private final ExtraMapper extraMapper;

    public ExtraService(ExtraRepository extraRepository, ExtraMapper extraMapper) {
        this.extraRepository = extraRepository;
        this.extraMapper = extraMapper;
    }

    public ExtraResponseDTO getExtraById(Long id) {
        Extra extra = extraRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Extra " + id + " niet gevonden."));

        return extraMapper.toDto(extra);
    }

    public List<ExtraResponseDTO> getAllCategories() {
        List<Extra> categories = extraRepository.findAll();

        return categories.stream().map(extraMapper::toDto).toList();
    }

    public ExtraResponseDTO createExtra(ExtraRequestDTO extraRequestDTO) {
        Extra extra = extraMapper.toEntity(extraRequestDTO);

        return extraMapper.toDto(extraRepository.save(extra));
    }

    public ExtraResponseDTO updateExtra(Long id, ExtraRequestDTO extraRequestDTO) {
        Extra extra = extraRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Extra " + id + " niet gevonden."));

        extra.setDescription(extraRequestDTO.getDescription());
        extra.setName(extraRequestDTO.getName());

        return extraMapper.toDto(extraRepository.save(extra));
    }

    public void deleteExtra(Long id) {
        Optional<Extra> optionalExtra = extraRepository.findById(id);

        if (optionalExtra.isPresent()){
            extraRepository.deleteById(id);
        }
    }

}
