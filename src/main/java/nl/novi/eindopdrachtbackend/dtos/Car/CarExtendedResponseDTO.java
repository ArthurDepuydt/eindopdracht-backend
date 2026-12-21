package nl.novi.eindopdrachtbackend.dtos.Car;

import nl.novi.eindopdrachtbackend.entities.Maintenance;
import nl.novi.eindopdrachtbackend.entities.Reservation;

import java.util.Set;

public class CarExtendedResponseDTO extends CarResponseDTO{
    private Set<Maintenance> maintenances;
    private Set<Reservation> reservations;

    public Set<Maintenance> getMaintenances() {
        return maintenances;
    }

    public void setMaintenances(Set<Maintenance> maintenances) {
        this.maintenances = maintenances;
    }

    public Set<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(Set<Reservation> reservations) {
        this.reservations = reservations;
    }
}
