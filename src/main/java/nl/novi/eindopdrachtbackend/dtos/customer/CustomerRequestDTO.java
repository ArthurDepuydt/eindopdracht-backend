package nl.novi.eindopdrachtbackend.dtos.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CustomerRequestDTO {

    @NotBlank(message = "De voornaam mag niet leeg zijn.")
    @Size(min = 2, max = 16, message = "De voornaam moet tussen 2 en 16 tekens lang zijn.")
    private String firstName;

    @NotBlank(message = "De achternaam mag niet leeg zijn.")
    @Size(min = 2, max = 16, message = "De achternaam moet tussen 2 en 16 tekens lang zijn.")
    private String lastName;

    @NotNull(message = "De geboortedatum mag niet leeg zijn.")
    private LocalDate dateOfBirth;

    private String phone;

    @Email(message = "De invoer moet een mailadres zijn.")
    @NotBlank(message = "Het mailadres mag niet leeg zijn.")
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
