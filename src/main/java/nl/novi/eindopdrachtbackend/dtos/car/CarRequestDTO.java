package nl.novi.eindopdrachtbackend.dtos.car;

import jakarta.validation.constraints.*;

public class CarRequestDTO {
    @NotBlank(message = "De nummerplaat van de wagen mag niet leeg zijn.")
    @Size(min = 6, max = 6, message = "De nummerplaat van de wagen moet exact 6 tekens bevatten, zonder streepjes.")
    private String licensePlate;

    @NotBlank(message = "Het merk van de wagen mag niet leeg zijn.")
    private String brand;

    @NotBlank(message = "Het model van de wagen mag niet leeg zijn.")
    private String model;

    @NotNull(message = "Het bouwjaar van de wagen mag niet leeg zijn.")
    @Min(value = 1885, message = "Het bouwjaar van de wagen moet 1885 of later zijn")
    @Max(value = 2000, message = "Het bouwjaar van de wagen moet 2000 of vroeger zijn: wij verhuren enkel old- en youngtimers")
    private Integer yearOfConstruction;

    private String image;

    @NotNull(message = "De prijs per dag van de wagen mag niet leeg zijn.")
    private Double pricePerDay;

    @NotNull(message = "De categorie van de wagen mag niet leeg zijn.")
    private Long category;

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

    public Integer getYearOfConstruction() {
        return yearOfConstruction;
    }

    public void setYearOfConstruction(Integer yearOfConstruction) {
        this.yearOfConstruction = yearOfConstruction;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public Long getCategory() {
        return category;
    }

    public void setCategory(Long category) {
        this.category = category;
    }
}
