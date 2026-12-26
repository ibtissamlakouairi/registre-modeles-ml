package master.inpt.registremodelesml.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import org.hibernate.validator.constraints.URL;

public record UserCreateRequest(

        @Pattern(regexp = "mr|miss|dr|")
        String title,

        @NotBlank
        @Size(min = 2, max = 50)
        String firstName,

        @NotBlank
        @Size(min = 2, max = 50)
        String lastName,

        @NotBlank
        @Email
        String email,

        @Size(min = 2, max = 100)
        String organization,

        @PastOrPresent
        LocalDate dateOfBirth,

        String phone,

        @URL
        String picture,

        @Valid
        LocationRequest location


) {
    public record LocationRequest(
            @Size(min = 5, max = 100) String street,
            @Size(min = 2, max = 30) String city,
            @Size(min = 2, max = 30) String state,
            @Size(min = 2, max = 30) String country,
            @Pattern(regexp = "^(\\+(0?[0-9]|1[0-3]):[0-5][0-9]|\\+14:00|-(0?[0-9]|1[0-1]):[0-5][0-9]|-12:00)$") String timezone
    ) {}
}
