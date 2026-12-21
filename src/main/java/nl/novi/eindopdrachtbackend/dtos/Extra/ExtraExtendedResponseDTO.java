package nl.novi.eindopdrachtbackend.dtos.Extra;

import nl.novi.eindopdrachtbackend.entities.Reservation;

import java.util.Set;

public class ExtraExtendedResponseDTO extends ExtraResponseDTO{
    private Set<Reservation> reservations;

    public Set<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(Set<Reservation> reservations) {
        this.reservations = reservations;
    }
}
