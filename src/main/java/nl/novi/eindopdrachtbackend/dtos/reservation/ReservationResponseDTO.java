package nl.novi.eindopdrachtbackend.dtos.reservation;


import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;
import nl.novi.eindopdrachtbackend.dtos.extra.ExtraResponseDTO;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;

import java.time.LocalDate;
import java.util.List;

public class ReservationResponseDTO {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalPrice;
    private ReservationStatus status;
    private CarResponseDTO car;
    private List<ExtraResponseDTO> extras;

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

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public CarResponseDTO getCar() {
        return car;
    }

    public void setCar(CarResponseDTO car) {
        this.car = car;
    }

    public List<ExtraResponseDTO> getExtras() {
        return extras;
    }

    public void setExtras(List<ExtraResponseDTO> extras) {
        this.extras = extras;
    }
}
