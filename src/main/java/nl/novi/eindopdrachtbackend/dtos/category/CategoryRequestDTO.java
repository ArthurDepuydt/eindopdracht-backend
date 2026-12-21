package nl.novi.eindopdrachtbackend.dtos.category;

import jakarta.validation.constraints.NotBlank;

public class CategoryRequestDTO {
    @NotBlank(message = "De naam van de categorie mag niet leeg zijn.")
    private String name;

    @NotBlank(message = "De beschrijving van de categorie mag niet leeg zijn.")
    private String description;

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
}
