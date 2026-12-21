package nl.novi.eindopdrachtbackend.dtos.maintenance;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class MaintenanceRequestDTO {
    @NotNull(message = "De startdatum van het onderhoud mag niet leeg zijn.")
    @FutureOrPresent(message = "De startdatum van het onderhoud moet vandaag of later zijn.")
    private LocalDate startDate;

    @NotNull(message = "De einddatum van het onderhoud mag niet leeg zijn.")
    @FutureOrPresent(message = "De einddatum van het onderhoud moet vandaag of later zijn.")
    private LocalDate endDate;

    @NotBlank(message = "De beschrijving van het onderhoud mag niet leeg zijn.")
    private String description;

    @NotNull(message = "De toegewezen auto van het onderhoud mag niet leeg zijn.")
    private Long car;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCar() {
        return car;
    }

    public void setCar(Long car) {
        this.car = car;
    }
}
