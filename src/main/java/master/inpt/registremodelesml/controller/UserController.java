package master.inpt.registremodelesml.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.dto.*;
import master.inpt.registremodelesml.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ApiResponse<UserPreviewResponse> getAll(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) int limit
    ) {
        return userService.getAll(page, limit);
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id) {
        return userService.getById(id.toString());
    }

    @PostMapping
    public UserResponse create(
            @Valid @RequestBody UserCreateRequest request
    ) {
        return userService.create(request);
    }

    @PatchMapping("/{id}")
    public UserResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody UserUpdateRequest request
    ) {
        return userService.update(id.toString(), request);
    }

    @DeleteMapping("/{id}")
    public java.util.Map<String, String> delete(
            @PathVariable UUID id
    ) {
        return java.util.Map.of(
                "id", userService.delete(id.toString())
        );
    }
}
