package nl.novi.eindopdrachtbackend.dtos.Customer;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class CustomerRequestDTO {

    @NotBlank(message = "Uw voornaam mag niet leeg zijn.")
    @Size(min = 2, max = 16, message = "Uw voornaam moet tussen 2 en 16 tekens lang zijn.")
    private String firstName;

    @NotBlank(message = "Uw achternaam mag niet leeg zijn.")
    @Size(min = 2, max = 16, message = "Uw achternaam moet tussen 2 en 16 tekens lang zijn.")
    private String lastName;

    @NotNull
    private LocalDate dateOfBirth;

    @Email
    @NotBlank
    private String email;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
