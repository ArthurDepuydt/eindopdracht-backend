package nl.novi.eindopdrachtbackend.dtos.Car;

import jakarta.validation.constraints.*;

public class CarRequestDTO {
    @NotBlank(message = "De nummerplaat van de wagen mag niet leeg zijn.")
    @Size(min = 6, max = 6, message = "De nummerplaat van de wagen moet exact 6 tekens bevatten, zonder streepjes.")
    private String licensePlate;

    @NotBlank(message = "Het merk van de wagen mag niet leeg zijn.")
    private String brand;

    @NotBlank(message = "Het model van de wagen mag niet leeg zijn.")
    private String model;

    @NotNull
    @Min(value = 1885, message = "Het bouwjaar van de wagen moet 1885 of later zijn")
    private int yearOfConstruction;

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYearOfConstruction() {
        return yearOfConstruction;
    }

    public void setYearOfConstruction(int yearOfConstruction) {
        this.yearOfConstruction = yearOfConstruction;
    }
}
