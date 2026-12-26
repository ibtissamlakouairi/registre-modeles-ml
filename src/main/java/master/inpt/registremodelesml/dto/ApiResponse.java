package master.inpt.registremodelesml.dto;

import java.util.List;

public record ApiResponse<T>(
        List<T> data,
        long total,
        int page,
        int limit
) {}

