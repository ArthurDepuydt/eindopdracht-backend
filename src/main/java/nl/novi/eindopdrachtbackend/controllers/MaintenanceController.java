package nl.novi.eindopdrachtbackend.controllers;

import jakarta.validation.Valid;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.dtos.maintenance.MaintenanceRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.maintenance.MaintenanceResponseDTO;
import nl.novi.eindopdrachtbackend.services.MaintenanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceResponseDTO> getMaintenanceById(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.getMaintenanceById(id));
    }

    @GetMapping("")
    public ResponseEntity<List<MaintenanceResponseDTO>> getAllMaintenances() {
        return ResponseEntity.ok(maintenanceService.getAllMaintenances());
    }

    @PostMapping
    public ResponseEntity<MaintenanceResponseDTO> createMaintenance(@Valid @RequestBody MaintenanceRequestDTO maintenanceRequestDTO){
        MaintenanceResponseDTO newMaintenance = maintenanceService.createMaintenance(maintenanceRequestDTO);
        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + newMaintenance.getId()).toUriString());
        return ResponseEntity.created(uri).body(newMaintenance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceResponseDTO> updateMaintenance(@Valid @PathVariable Long id, @RequestBody MaintenanceRequestDTO maintenanceRequestDTO){
        return ResponseEntity.ok(maintenanceService.updateMaintenance(id, maintenanceRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMaintenance(@PathVariable Long id){
        maintenanceService.deleteMaintenance(id);
        return ResponseEntity.noContent().build();
    }

}
