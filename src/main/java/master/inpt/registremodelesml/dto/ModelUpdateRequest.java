package master.inpt.registremodelesml.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

import java.util.List;

public record ModelUpdateRequest(
        @Size(min = 3, max = 50)
        String name,
        @Size(min = 6, max = 1000)
        String description,
        @Pattern(regexp = "pytorch|tensorflow|sklearn|xgboost|other")
        String framework,
        String version,
        @Size(min = 6, max = 200)
        @URL
        String artifactUrl,
        List<String> tags
) {}