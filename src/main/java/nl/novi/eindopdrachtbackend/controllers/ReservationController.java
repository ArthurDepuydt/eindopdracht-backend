package nl.novi.eindopdrachtbackend.controllers;

import jakarta.validation.Valid;
import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.reservation.ReservationResponseDTO;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.services.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDTO> getReservationById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getReservationById(id));
    }

    @GetMapping("")
    public ResponseEntity<List<ReservationResponseDTO>> getReservations(@RequestParam(required = false) Long carId,
                                                        @RequestParam(required = false) ReservationStatus status
    )
    {
        return ResponseEntity.ok(reservationService.getReservations(carId, status));
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> createReservation(@Valid @RequestBody ReservationRequestDTO reservationRequestDTO){
        ReservationResponseDTO newReservation = reservationService.createReservation(reservationRequestDTO);
        URI uri = URI.create(ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/" + newReservation.getId()).toUriString());
        return ResponseEntity.created(uri).body(newReservation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponseDTO> updateReservation(@PathVariable Long id,
                                                                    @Valid @RequestBody ReservationRequestDTO reservationRequestDTO){
        return ResponseEntity.ok(reservationService.updateReservation(id, reservationRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReservation(@PathVariable Long id){
        reservationService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }

}
