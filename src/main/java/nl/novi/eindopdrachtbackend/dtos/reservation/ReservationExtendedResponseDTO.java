package nl.novi.eindopdrachtbackend.dtos.reservation;

import nl.novi.eindopdrachtbackend.dtos.customer.CustomerResponseDTO;

public class ReservationExtendedResponseDTO extends ReservationResponseDTO {
    private CustomerResponseDTO customer;

    public CustomerResponseDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerResponseDTO customer) {
        this.customer = customer;
    }
}
