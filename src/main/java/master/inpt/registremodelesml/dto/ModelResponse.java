
package master.inpt.registremodelesml.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ModelResponse(
        String id,
        String name,
        String description,
        String framework,
        String version,
        String artifactUrl,
        Integer downloads,
        List<String> tags,
        LocalDateTime publishDate,
        UserPreviewResponse owner
) {}
