package nl.novi.eindopdrachtbackend.controllers;

import jakarta.validation.Valid;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.services.ExtraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/extra")
public class ExtraController {

    private final ExtraService extraService;

    public ExtraController(ExtraService extraService) {
        this.extraService = extraService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExtraResponseDTO> getExtraById(@PathVariable Long id) {
        return ResponseEntity.ok(extraService.getExtraById(id));
    }

    @GetMapping("")
    public ResponseEntity<List<ExtraResponseDTO>> getAllCategories() {
        return ResponseEntity.ok(extraService.getAllCategories());
    }

    @PostMapping
    public ResponseEntity<ExtraResponseDTO> createExtra(@Valid @RequestBody ExtraRequestDTO extraRequestDTO){
        ExtraResponseDTO newExtra = extraService.createExtra(extraRequestDTO);
        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + newExtra.getId()).toUriString());
        return ResponseEntity.created(uri).body(newExtra);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExtraResponseDTO> updateExtra(@Valid @PathVariable Long id, @RequestBody ExtraRequestDTO extraRequestDTO){
        return ResponseEntity.ok(extraService.updateExtra(id, extraRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExtra(@PathVariable Long id){
        extraService.deleteExtra(id);
        return ResponseEntity.noContent().build();
    }

}
