package master.inpt.registremodelesml.repository;

import master.inpt.registremodelesml.model.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluationRepository
        extends JpaRepository<Evaluation, String> {
    // Récupérer toutes les évaluations
    List<Evaluation> findAllByOrderByPublishDateDesc();

    // Récupérer les évaluations d'un modèle
    List<Evaluation> findByModelIdOrderByPublishDateDesc(String modelId);

    // Récupérer les évaluations d'un auteur
    List<Evaluation> findByAuthorIdOrderByPublishDateDesc(String authorId);

    // Supprimer les évaluations liées à un modèle
    void deleteByModelId(String modelId);

    // Supprimer les évaluations liées à un utilisateur
    void deleteByAuthorId(String authorId);
}