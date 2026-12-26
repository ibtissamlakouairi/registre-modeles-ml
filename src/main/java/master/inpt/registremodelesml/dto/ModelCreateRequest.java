package master.inpt.registremodelesml.dto;


import jakarta.validation.constraints.*;
import java.util.List;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;

public record ModelCreateRequest(

        @NotBlank
        @Size(min = 3, max = 50)
        String name,

        @Size(min = 6, max = 1000)
        String description,


        @NotBlank
        @Pattern( regexp = "pytorch|tensorflow|sklearn|xgboost|other")
        String framework,


        @NotBlank
        String version,

        @Size(min = 6, max = 200)
        @URL
        String artifactUrl,

        List<String> tags,

        @NotBlank
        String owner

) {}