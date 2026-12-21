package nl.novi.eindopdrachtbackend.dtos.Extra;

import nl.novi.eindopdrachtbackend.entities.Reservation;

import java.util.Set;

public class ExtraResponseDTO {
    private Long id;
    private String name;
    private String description;
    private double pricePerDay;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
}
