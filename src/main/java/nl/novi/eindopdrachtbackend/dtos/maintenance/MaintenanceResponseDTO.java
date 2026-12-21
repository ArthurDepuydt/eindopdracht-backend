package nl.novi.eindopdrachtbackend.dtos.maintenance;

import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;

import java.time.LocalDate;

public class MaintenanceResponseDTO {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    private CarResponseDTO car;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public CarResponseDTO getCar() {
        return car;
    }

    public void setCar(CarResponseDTO car) {
        this.car = car;
    }
}
