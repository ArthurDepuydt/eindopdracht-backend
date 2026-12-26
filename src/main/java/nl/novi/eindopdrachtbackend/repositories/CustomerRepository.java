package nl.novi.eindopdrachtbackend.repositories;

import nl.novi.eindopdrachtbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
