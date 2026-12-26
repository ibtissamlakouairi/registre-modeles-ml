package master.inpt.registremodelesml.service;


import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.dto.*;
import master.inpt.registremodelesml.model.*;
import master.inpt.registremodelesml.exeption.ResourceNotFoundException;
import master.inpt.registremodelesml.repository.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelRepository modelRepository;
    private final EvaluationRepository evaluationRepository;

    private User getUser(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found: " + id
                ));
    }

    private UserPreviewResponse toPreview(User u) {
        return new UserPreviewResponse(
                u.getId(), u.getTitle(), u.getFirstName(),
                u.getLastName(), u.getPicture()
        );
    }

    private UserResponse toResponse(User u) {
        UserCreateRequest.LocationRequest loc = null;

        if (u.getLocation() != null) {
            Location l = u.getLocation();
            loc = new UserCreateRequest.LocationRequest(
                    l.getStreet(), l.getCity(), l.getState(),
                    l.getCountry(), l.getTimezone()
            );
        }

        return new UserResponse(
                u.getId(), u.getTitle(), u.getFirstName(),
                u.getLastName(), u.getEmail(), u.getOrganization(),
                u.getDateOfBirth(), u.getRegisterDate(),
                u.getPhone(), u.getPicture(), loc
        );
    }

    public ApiResponse<UserPreviewResponse> getAll(
            int page, int limit) {

        Pageable pageable = PageRequest.of(
                page - 1, limit,
                Sort.by("registerDate").descending()
        );

        Page<User> result = userRepository.findAll(pageable);

        return new ApiResponse<>(
                result.getContent().stream()
                        .map(this::toPreview).toList(),
                result.getTotalElements(),
                page,
                limit
        );
    }

    public UserResponse getById(String id) {
        return toResponse(getUser(id));
    }

    public UserResponse create(UserCreateRequest request) {

        if (request.dateOfBirth() != null && request.dateOfBirth().isBefore(LocalDate.of(1900, 1, 1))) {
            throw new IllegalArgumentException("dateOfBirth must be on or after 1900-01-01");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();

        user.setTitle(request.title());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setOrganization(request.organization());
        user.setDateOfBirth(request.dateOfBirth());
        user.setPhone(request.phone());
        user.setPicture(request.picture());

        if (request.location() != null) {
            var l = request.location();
            user.setLocation(new Location(
                    l.street(), l.city(), l.state(),
                    l.country(), l.timezone()
            ));
        }

        return toResponse(userRepository.save(user));
    }

    public UserResponse update(
            String id, UserUpdateRequest request) {

        User user = getUser(id);

        if (request.title() != null)
            user.setTitle(request.title());

        if (request.firstName() != null)
            user.setFirstName(request.firstName());

        if (request.lastName() != null)
            user.setLastName(request.lastName());

        if (request.organization() != null)
            user.setOrganization(request.organization());

        if (request.dateOfBirth() != null) {
            if (request.dateOfBirth().isBefore(LocalDate.of(1900, 1, 1))) {
                throw new IllegalArgumentException("dateOfBirth must be on or after 1900-01-01");
            }
            user.setDateOfBirth(request.dateOfBirth());
        }

        if (request.phone() != null)
            user.setPhone(request.phone());
        if (request.picture() != null)
            user.setPicture(request.picture());

        if (request.location() != null) {
            var l = request.location();
            Location existing = user.getLocation() != null ? user.getLocation() : new Location();
            if (l.street() != null) existing.setStreet(l.street());
            if (l.city() != null) existing.setCity(l.city());
            if (l.state() != null) existing.setState(l.state());
            if (l.country() != null) existing.setCountry(l.country());
            if (l.timezone() != null) existing.setTimezone(l.timezone());
            user.setLocation(existing);
        }

        return toResponse(userRepository.save(user));
    }

    @Transactional
    public String delete(String id) {

        User user = getUser(id);

        // Récupérer les modèles de cet utilisateur
        List<Model> models = modelRepository
                .findByOwnerIdOrderByPublishDateDesc(id);

        // Supprimer les évaluations liées à ces modèles
        // et les évaluations écrites par cet utilisateur
        for (Model model : models) {
            evaluationRepository.deleteByModelId(model.getId());
        }

        evaluationRepository.deleteByAuthorId(id);

        modelRepository.deleteAll(models);

        userRepository.delete(user);

        return id;
    }
}

