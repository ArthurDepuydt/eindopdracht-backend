package nl.novi.eindopdrachtbackend.repositories;

import nl.novi.eindopdrachtbackend.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
