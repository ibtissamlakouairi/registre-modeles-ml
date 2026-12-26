package master.inpt.registremodelesml.dto;

public record UserPreviewResponse(
        String id,
        String title,
        String firstName,
        String lastName,
        String picture
) {}
