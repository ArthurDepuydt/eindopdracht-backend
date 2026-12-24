package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.maintenance.MaintenanceRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.maintenance.MaintenanceResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Maintenance;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {

    private CarMapper carMapper;

    public MaintenanceMapper(CarMapper carMapper) {
        this.carMapper = carMapper;
    }

    public Maintenance toEntity(MaintenanceRequestDTO maintenanceRequestDTO){
        Maintenance maintenance = new Maintenance();

        maintenance.setDescription(maintenanceRequestDTO.getDescription());
        maintenance.setEndDate(maintenanceRequestDTO.getEndDate());
        maintenance.setStartDate(maintenanceRequestDTO.getStartDate());

        return  maintenance;
    }

    public MaintenanceResponseDTO toDto(Maintenance maintenance){
        MaintenanceResponseDTO maintenanceResponseDTO = new MaintenanceResponseDTO();

        maintenanceResponseDTO.setDescription(maintenance.getDescription());
        maintenanceResponseDTO.setEndDate(maintenance.getEndDate());
        maintenanceResponseDTO.setStartDate(maintenance.getStartDate());
        maintenanceResponseDTO.setId(maintenance.getId());
        maintenanceResponseDTO.setCar(carMapper.toDTO(maintenance.getCar()));

        return maintenanceResponseDTO;
    }
}
