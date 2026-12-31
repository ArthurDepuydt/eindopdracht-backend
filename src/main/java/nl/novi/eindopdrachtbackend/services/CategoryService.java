package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.category.CategoryRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.category.CategoryResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Car;
import nl.novi.eindopdrachtbackend.entities.Category;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.CategoryMapper;
import nl.novi.eindopdrachtbackend.repositories.CarRepository;
import nl.novi.eindopdrachtbackend.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CarRepository carRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CarRepository carRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.carRepository = carRepository;
        this.categoryMapper = categoryMapper;
    }

    public CategoryResponseDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Categorie " + id + " niet gevonden."));

        return categoryMapper.toDTO(category);
    }

    public List<CategoryResponseDTO> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categories.stream().map(categoryMapper::toDTO).toList();
    }

    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        Category category = categoryMapper.toEntity(categoryRequestDTO);

        return categoryMapper.toDTO(categoryRepository.save(category));
    }

    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryRequestDTO) {
        Category category = categoryRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Categorie " + id + " niet gevonden."));

        category.setDescription(categoryRequestDTO.getDescription());
        category.setName(categoryRequestDTO.getName());

        return categoryMapper.toDTO(categoryRepository.save(category));
    }

    public void deleteCategory(Long id) {
        Optional<Category> optionalCategory = categoryRepository.findById(id);

        if (optionalCategory.isPresent()){
            List<Car> carsOfCategory = carRepository.findByCategory_Id(id);
            if (carsOfCategory.isEmpty()){
                categoryRepository.deleteById(id);
            }
            else {
                throw new ConflictException("Je kunt deze category niet verwijderen zolang er wagens aan gekoppeld zijn.");
            }
        }
    }

}
