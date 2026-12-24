package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.category.CategoryRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.category.CategoryResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO categoryRequestDTO){
        Category category = new Category();

        category.setName(categoryRequestDTO.getName());
        category.setDescription(categoryRequestDTO.getDescription());

        return  category;
    }

    public CategoryResponseDTO toDto(Category category){
        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();

        categoryResponseDTO.setDescription(category.getDescription());
        categoryResponseDTO.setId(category.getId());
        categoryResponseDTO.setName(category.getName());

        return categoryResponseDTO;
    }
}
