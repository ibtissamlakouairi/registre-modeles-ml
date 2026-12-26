
package master.inpt.registremodelesml.service;

import master.inpt.registremodelesml.dto.ApiResponse;
import master.inpt.registremodelesml.dto.ModelCreateRequest;
import master.inpt.registremodelesml.dto.ModelUpdateRequest;
import master.inpt.registremodelesml.dto.ModelPreviewResponse;
import master.inpt.registremodelesml.dto.ModelResponse;
import master.inpt.registremodelesml.dto.UserPreviewResponse;
import master.inpt.registremodelesml.exeption.ResourceNotFoundException;

import master.inpt.registremodelesml.model.Model;
import master.inpt.registremodelesml.model.User;


import master.inpt.registremodelesml.repository.ModelRepository;
import master.inpt.registremodelesml.repository.UserRepository;
import master.inpt.registremodelesml.repository.EvaluationRepository;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ModelService {

    private final ModelRepository modelRepository;
    private final UserRepository userRepository;
    private final EvaluationRepository evaluationRepository;

    public ModelService(
            ModelRepository modelRepository,
            UserRepository userRepository,
            EvaluationRepository evaluationRepository) {

        this.modelRepository = modelRepository;
        this.userRepository = userRepository;
        this.evaluationRepository = evaluationRepository;
    }

    private Model getModel(String id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Model not found: " + id
                ));
    }

    private UserPreviewResponse toUserPreview(User user) {
        return new UserPreviewResponse(
                user.getId(),
                user.getTitle(),
                user.getFirstName(),
                user.getLastName(),
                user.getPicture()
        );
    }

    private ModelPreviewResponse toPreview(Model model) {
        String description = model.getDescription();
        if (description != null && description.length() > 50) {
            description = description.substring(0, 50);
        }
        return new ModelPreviewResponse(
                model.getId(),
                model.getName(),
                description,
                model.getFramework(),
                model.getVersion(),
                model.getDownloads(),
                model.getTags(),
                model.getPublishDate(),
                toUserPreview(model.getOwner())
        );
    }

    private ModelResponse toResponse(Model model) {
        return new ModelResponse(
                model.getId(),
                model.getName(),
                model.getDescription(),
                model.getFramework(),
                model.getVersion(),
                model.getArtifactUrl(),
                model.getDownloads(),
                model.getTags(),
                model.getPublishDate(),
                toUserPreview(model.getOwner())
        );
    }

    private ApiResponse<ModelPreviewResponse> paginate(
            List<Model> models, int page, int limit) {

        int start = (page - 1) * limit;

        List<ModelPreviewResponse> data = models.stream()
                .skip(start)
                .limit(limit)
                .map(this::toPreview)
                .toList();

        return new ApiResponse<>(
                data, models.size(), page, limit
        );
    }

    public ApiResponse<ModelPreviewResponse> getAll(
            int page, int limit) {

        List<Model> models = modelRepository
                .findAll(Sort.by("publishDate").descending());

        return paginate(models, page, limit);
    }

    public ApiResponse<ModelPreviewResponse> getByOwner(
            String ownerId, int page, int limit) {

        if (!userRepository.existsById(ownerId)) {
            throw new ResourceNotFoundException("User not found: " + ownerId);
        }

        List<Model> models = modelRepository
                .findByOwnerIdOrderByPublishDateDesc(ownerId);

        return paginate(models, page, limit);
    }

    public ApiResponse<ModelPreviewResponse> getByTag(
            String tag, int page, int limit) {

        List<Model> models = modelRepository
                .findDistinctByTagsContainingOrderByPublishDateDesc(tag);

        return paginate(models, page, limit);
    }

    public ModelResponse getById(String id) {
        return toResponse(getModel(id));
    }

    public ModelResponse create(ModelCreateRequest request) {

        master.inpt.registremodelesml.model.User owner =
                userRepository.findById(request.owner())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Owner not found"
                        ));

        Model model = new Model();

        model.setName(request.name());
        model.setDescription(request.description());
        model.setFramework(request.framework());
        model.setVersion(request.version());
        model.setArtifactUrl(request.artifactUrl());

        model.setTags(
                request.tags() == null ? List.of() : request.tags()
        );

        model.setDownloads(0);

        model.setOwner(owner);

        return toResponse(modelRepository.save(model));
    }

    public ModelResponse update(
            String id, ModelUpdateRequest request) {

        Model model = getModel(id);

        if (request.name() != null) {
            model.setName(request.name());
        }

        if (request.description() != null) {
            model.setDescription(request.description());
        }

        if (request.framework() != null) {
            model.setFramework(request.framework());
        }

        if (request.version() != null) {
            model.setVersion(request.version());
        }

        if (request.artifactUrl() != null) {
            model.setArtifactUrl(request.artifactUrl());
        }

        if (request.tags() != null) {
            model.setTags(request.tags());
        }

        return toResponse(modelRepository.save(model));
    }

    @Transactional
    public String delete(String id) {

        Model model = getModel(id);

        evaluationRepository.deleteByModelId(id);

        modelRepository.delete(model);

        return id;
    }
}
