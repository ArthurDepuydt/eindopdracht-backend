package nl.novi.eindopdrachtbackend.controllers;

import jakarta.validation.Valid;
import nl.novi.eindopdrachtbackend.dtos.car.CarRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;
import nl.novi.eindopdrachtbackend.services.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/car")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarResponseDTO> getCarById(@PathVariable Long id) {
        return ResponseEntity.ok(carService.getCarById(id));
    }

    @GetMapping("")
    public ResponseEntity<List<CarResponseDTO>> getCars(@RequestParam(required = false) Long categoryId,
                                                                  @RequestParam(required = false) Integer startYear,
                                                                  @RequestParam(required = false) Integer endYear,
                                                                  @RequestParam(required = false) LocalDate startDate,
                                                                  @RequestParam(required = false) LocalDate endDate,
                                                                  @RequestParam(required = false) boolean available
                                                                  )
    {
       return ResponseEntity.ok(carService.getCars(categoryId, startYear, endYear, startDate, endDate));
    }

    @PostMapping
    public ResponseEntity<CarResponseDTO> createCar(@Valid @RequestBody CarRequestDTO carRequestDTO){
        CarResponseDTO newCar = carService.createCar(carRequestDTO);
        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + newCar.getId()).toUriString());
        return ResponseEntity.created(uri).body(newCar);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarResponseDTO> updateCar(@PathVariable Long id, @Valid @RequestBody CarRequestDTO carRequestDTO){
        return ResponseEntity.ok(carService.updateCar(id, carRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCar(@PathVariable Long id){
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }

}
