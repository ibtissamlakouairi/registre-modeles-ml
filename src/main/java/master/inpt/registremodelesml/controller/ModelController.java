package master.inpt.registremodelesml.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.dto.*;
import master.inpt.registremodelesml.service.ModelService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/models")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    @GetMapping
    public ApiResponse<ModelPreviewResponse> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return modelService.getAll(page, limit);
    }

    @GetMapping("/{id}")
    public ModelResponse getById(@PathVariable UUID id) {
        return modelService.getById(id.toString());
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<ModelPreviewResponse> getByOwner(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return modelService.getByOwner(userId.toString(), page, limit);
    }

    @GetMapping("/tag/{tag}")
    public ApiResponse<ModelPreviewResponse> getByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return modelService.getByTag(tag, page, limit);
    }

    @PostMapping
    public ModelResponse create(
            @Valid @RequestBody ModelCreateRequest request
    ) {
        return modelService.create(request);
    }

    @PatchMapping("/{id}")
    public ModelResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody ModelUpdateRequest request
    ) {
        return modelService.update(id.toString(), request);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(
            @PathVariable UUID id
    ) {
        return Map.of("id", modelService.delete(id.toString()));
    }
}
