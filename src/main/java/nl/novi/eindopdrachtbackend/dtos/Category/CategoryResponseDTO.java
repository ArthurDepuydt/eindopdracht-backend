package nl.novi.eindopdrachtbackend.dtos.Category;

import nl.novi.eindopdrachtbackend.entities.Car;

import java.util.HashSet;
import java.util.Set;

public class CategoryResponseDTO {
    private Long id;
    private String name;
    private String description;
    private Set<Car> cars = new HashSet<>();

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

    public Set<Car> getCars() {
        return cars;
    }

    public void setCars(Set<Car> cars) {
        this.cars = cars;
    }
}
