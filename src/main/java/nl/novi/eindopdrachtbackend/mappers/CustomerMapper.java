package nl.novi.eindopdrachtbackend.mappers;

import nl.novi.eindopdrachtbackend.dtos.customer.CustomerRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.customer.CustomerResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequestDTO customerRequestDTO){
        Customer customer = new Customer();

        customer.setDateOfBirth(customerRequestDTO.getDateOfBirth());
        customer.setEmail(customerRequestDTO.getEmail());
        customer.setFirstName(customerRequestDTO.getFirstName());
        customer.setLastName(customerRequestDTO.getLastName());
        customer.setPhone(customerRequestDTO.getPhone());

        return  customer;
    }

    public CustomerResponseDTO toDto(Customer customer){
        CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();

        customerResponseDTO.setDateOfBirth(customer.getDateOfBirth());
        customerResponseDTO.setEmail(customer.getEmail());
        customerResponseDTO.setFirstName(customer.getFirstName());
        customerResponseDTO.setLastName(customer.getLastName());
        customerResponseDTO.setPhone(customer.getPhone());
        customerResponseDTO.setId(customer.getId());

        return customerResponseDTO;
    }
}
