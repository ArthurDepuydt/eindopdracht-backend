package nl.novi.eindopdrachtbackend.dtos.extra;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ExtraRequestDTO {
    @NotBlank(message = "De naam van de extra mag niet leeg zijn.")
    @Size(min = 2, max = 24, message = "De naam moet tussen 2 en 24 tekens lang zijn.")
    private String name;

    @NotBlank(message = "De beschrijving van de extra mag niet leeg zijn.")
    private String description;

    @NotNull(message = "De prijs van de extra mag niet leeg zijn.")
    private Double pricePerDay;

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

    public Double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
}
