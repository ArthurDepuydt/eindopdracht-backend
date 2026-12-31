package nl.novi.eindopdrachtbackend.services;

import nl.novi.eindopdrachtbackend.dtos.customer.CustomerRequestDTO;
import nl.novi.eindopdrachtbackend.dtos.customer.CustomerResponseDTO;
import nl.novi.eindopdrachtbackend.entities.Category;
import nl.novi.eindopdrachtbackend.entities.Customer;
import nl.novi.eindopdrachtbackend.entities.Reservation;
import nl.novi.eindopdrachtbackend.enums.ReservationStatus;
import nl.novi.eindopdrachtbackend.exceptions.BadRequestException;
import nl.novi.eindopdrachtbackend.exceptions.ConflictException;
import nl.novi.eindopdrachtbackend.exceptions.ResourceNotFoundException;
import nl.novi.eindopdrachtbackend.mappers.CustomerMapper;
import nl.novi.eindopdrachtbackend.repositories.CustomerRepository;
import nl.novi.eindopdrachtbackend.repositories.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final ReservationRepository reservationRepository;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepository customerRepository, ReservationRepository reservationRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.reservationRepository = reservationRepository;
        this.customerMapper = customerMapper;
    }

    public Customer checkIfCustomerExists(Long id){
        return customerRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Klant " + id + " niet gevonden."));
    }

    public CustomerResponseDTO getCustomerById(Long id) {
        Customer customer = checkIfCustomerExists(id);

        return customerMapper.toDTO(customer);
    }

    public List<CustomerResponseDTO> getAllCustomers() {
        List<Customer> categories = customerRepository.findAll();

        return categories.stream().map(customerMapper::toDTO).toList();
    }

    public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO) {

        if (customerRequestDTO.getDateOfBirth().isAfter(LocalDate.now().minusYears(18))){
            throw new BadRequestException("Een klant moet minstens 18 jaar oud zijn.");
        }

        Customer customer = customerMapper.toEntity(customerRequestDTO);

        return customerMapper.toDTO(customerRepository.save(customer));
    }

    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO) {
        Customer customer = checkIfCustomerExists(id);

        if (customerRequestDTO.getDateOfBirth().isAfter(LocalDate.now().minusYears(18))){
            throw new BadRequestException("Een klant moet minstens 18 jaar oud zijn.");
        }

        customer.setPhone(customerRequestDTO.getPhone());
        customer.setLastName(customerRequestDTO.getLastName());
        customer.setFirstName(customerRequestDTO.getFirstName());
        customer.setEmail(customerRequestDTO.getEmail());
        customer.setDateOfBirth(customerRequestDTO.getDateOfBirth());

        return customerMapper.toDTO(customerRepository.save(customer));
    }

    @Transactional
    public void deleteCustomer(Long id) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);

        if (optionalCustomer.isPresent()){
            List<Long> idOfActiveReservations = new ArrayList<>();
            Customer customer = optionalCustomer.get();

            for (Reservation reservation : reservationRepository.findByCustomer_Id(id)){
                if (!reservation.getStatus().equals(ReservationStatus.CANCELLED)){
                    idOfActiveReservations.add(reservation.getId());
                }
            }

            if (idOfActiveReservations.isEmpty()){
                for (Reservation reservation : customer.getReservations()){
                    reservationRepository.deleteById(reservation.getId());
                }
                customerRepository.deleteById(id);
            }
            else{
                throw new ConflictException("Je kunt deze klant niet verwijderen zolang er nog reserveringen " +
                        "aan gekoppeld zijn. Momenteel zijn er " + idOfActiveReservations.size() + " reserveringen gekoppeld" +
                        " met id " + idOfActiveReservations + "." );
            }
        }
    }

}
