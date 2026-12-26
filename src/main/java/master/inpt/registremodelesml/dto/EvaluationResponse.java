
package master.inpt.registremodelesml.dto;

import java.time.LocalDateTime;

public record EvaluationResponse(
        String id,
        String metric,
        Double value,
        String datasetName,
        String comment,
        UserPreviewResponse author,
        String model,
        LocalDateTime publishDate
) {}
