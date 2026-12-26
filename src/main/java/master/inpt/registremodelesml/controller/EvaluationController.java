package master.inpt.registremodelesml.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.dto.*;
import master.inpt.registremodelesml.service.EvaluationService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/evaluations")
@RequiredArgsConstructor
public class EvaluationController {

    private final EvaluationService evaluationService;

    @GetMapping
    public ApiResponse<EvaluationResponse> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return evaluationService.getAll(page, limit);
    }

    @GetMapping("/model/{modelId}")
    public ApiResponse<EvaluationResponse> getByModel(
            @PathVariable UUID modelId,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return evaluationService.getByModel(modelId.toString(), page, limit);
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<EvaluationResponse> getByUser(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return evaluationService.getByAuthor(userId.toString(), page, limit);
    }

    @PostMapping
    public EvaluationResponse create(
            @Valid @RequestBody EvaluationCreateRequest request
    ) {
        return evaluationService.create(request);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(
            @PathVariable UUID id
    ) {
        return Map.of("id", evaluationService.delete(id.toString()));
    }
}
