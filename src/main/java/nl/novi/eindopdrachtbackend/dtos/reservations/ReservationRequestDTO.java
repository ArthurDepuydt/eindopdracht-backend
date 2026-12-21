package nl.novi.eindopdrachtbackend.dtos.reservations;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Set;

public class ReservationRequestDTO {
    @NotNull(message = "De startdatum van de reservatie mag niet leeg zijn.")
    @FutureOrPresent(message = "De startdatum van de reservatie moet vandaag of later zijn.")
    private LocalDate startDate;

    @NotNull(message = "De einddatum van de reservatie mag niet leeg zijn.")
    @FutureOrPresent(message = "De einddatum van de reservatie moet vandaag of later zijn.")
    private LocalDate endDate;

    @NotNull(message = "De wagen van de reservatie mag niet leeg zijn.")
    private Long car;

    private Set<Long> extras;

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Long getCar() {
        return car;
    }

    public void setCar(Long car) {
        this.car = car;
    }

    public Set<Long> getExtras() {
        return extras;
    }

    public void setExtras(Set<Long> extras) {
        this.extras = extras;
    }
}
