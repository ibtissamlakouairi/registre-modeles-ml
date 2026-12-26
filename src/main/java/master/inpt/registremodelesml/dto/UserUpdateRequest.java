
package master.inpt.registremodelesml.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDate;

public record UserUpdateRequest(
        @Pattern(regexp = "mr|miss|dr|")
        String title,
        @Size(min = 2, max = 50)
        String firstName,
        @Size(min = 2, max = 50)
        String lastName,
        @Size(min = 2, max = 100)
        String organization,
        @PastOrPresent
        LocalDate dateOfBirth,
        String phone,
        @URL
        String picture,
        @Valid
        UserCreateRequest.LocationRequest location
) {}
