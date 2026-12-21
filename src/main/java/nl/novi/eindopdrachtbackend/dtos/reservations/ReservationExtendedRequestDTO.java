package nl.novi.eindopdrachtbackend.dtos.reservations;

import jakarta.validation.constraints.NotNull;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;

public class ReservationExtendedRequestDTO extends ReservationRequestDTO{
    private ReservationStatus status;

    @NotNull(message = "De klant voor wie de reservatie is mag niet leeg zijn.")
    private Long customer;

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Long getCustomer() {
        return customer;
    }

    public void setCustomer(Long customer) {
        this.customer = customer;
    }
}
