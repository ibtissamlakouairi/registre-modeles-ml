
package master.inpt.registremodelesml.service;

import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.dto.*;
import master.inpt.registremodelesml.model.*;
import master.inpt.registremodelesml.exeption.ResourceNotFoundException;
import master.inpt.registremodelesml.repository.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.hibernate.validator.constraints.URL;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final UserRepository userRepository;
    private final ModelRepository modelRepository;

    private UserPreviewResponse toPreview(User u) {
        return new UserPreviewResponse(
                u.getId(), u.getTitle(), u.getFirstName(),
                u.getLastName(), u.getPicture()
        );
    }

    private EvaluationResponse toResponse(Evaluation e) {
        return new EvaluationResponse(
                e.getId(), e.getMetric(), e.getValue(),
                e.getDatasetName(), e.getComment(),
                toPreview(e.getAuthor()),
                e.getModel().getId(), e.getPublishDate()
        );
    }

    private ApiResponse<EvaluationResponse> paginate(
            List<Evaluation> evaluations, int page, int limit) {

        int start = (page - 1) * limit;

        List<EvaluationResponse> data = evaluations.stream()
                .skip(start)
                .limit(limit)
                .map(this::toResponse)
                .toList();

        return new ApiResponse<>(
                data, evaluations.size(), page, limit
        );
    }

    public ApiResponse<EvaluationResponse> getAll(
            int page, int limit) {

        List<Evaluation> evaluations =
                evaluationRepository.findAllByOrderByPublishDateDesc();

        return paginate(evaluations, page, limit);
    }

    public ApiResponse<EvaluationResponse> getByModel(
            String modelId, int page, int limit) {

        if (!modelRepository.existsById(modelId)) {
            throw new ResourceNotFoundException("Model not found");
        }

        return paginate(
                evaluationRepository
                        .findByModelIdOrderByPublishDateDesc(modelId),
                page, limit
        );
    }

    public ApiResponse<EvaluationResponse> getByAuthor(
            String userId, int page, int limit) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }

        return paginate(
                evaluationRepository
                        .findByAuthorIdOrderByPublishDateDesc(userId),
                page, limit
        );
    }

    public EvaluationResponse create(
            EvaluationCreateRequest request) {

        User author = userRepository.findById(request.author())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found"
                ));

        if (request.value() < 0) {
            throw new IllegalArgumentException(
                    "Evaluation value must be positive or zero"
            );
        }

        Model model = modelRepository.findById(request.model())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Model not found"
                ));
        if (
                (request.metric().equals("accuracy")
                        || request.metric().equals("f1")
                        || request.metric().equals("auc"))
                        && request.value() > 1
        ) {
            throw new IllegalArgumentException(
                    "This metric must be between 0 and 1"
            );
        }

        Evaluation evaluation = new Evaluation();

        evaluation.setMetric(request.metric());
        evaluation.setValue(request.value());
        evaluation.setDatasetName(request.datasetName());
        evaluation.setComment(request.comment());
        evaluation.setAuthor(author);
        evaluation.setModel(model);

        return toResponse(
                evaluationRepository.save(evaluation)
        );
    }

    public String delete(String id) {

        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Evaluation not found: " + id
                ));

        evaluationRepository.delete(evaluation);

        return id;
    }
}
