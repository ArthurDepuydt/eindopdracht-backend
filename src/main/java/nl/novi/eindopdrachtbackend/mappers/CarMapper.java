package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.car.CarRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.car.CarResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    private CategoryMapper categoryMapper;

    public CarMapper(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    public Car toEntity(CarRequestDTO carDTO){
        Car car = new Car();

        car.setBrand(carDTO.getBrand());
        car.setModel(carDTO.getModel());
        car.setImage(carDTO.getImage());
        car.setLicensePlate(carDTO.getLicensePlate());
        car.setYearOfConstruction(carDTO.getYearOfConstruction());
        car.setPricePerDay(carDTO.getPricePerDay());

        return car;
    }

    public CarResponseDTO toDTO(Car car){
        CarResponseDTO carDTO = new CarResponseDTO();

        carDTO.setBrand(car.getBrand());
        carDTO.setModel(car.getModel());
        carDTO.setCategory(categoryMapper.toDTO(car.getCategory()));
        carDTO.setImage(car.getImage());
        carDTO.setLicensePlate(car.getLicensePlate());
        carDTO.setYearOfConstruction(car.getYearOfConstruction());
        carDTO.setPricePerDay(car.getPricePerDay());
        carDTO.setId(car.getId());

        return carDTO;
    }
}
