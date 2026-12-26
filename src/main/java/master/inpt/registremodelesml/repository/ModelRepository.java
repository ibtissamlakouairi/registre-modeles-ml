
package master.inpt.registremodelesml.repository;

import master.inpt.registremodelesml.model.Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ModelRepository
        extends JpaRepository<Model, String> {

    List<Model> findByOwnerIdOrderByPublishDateDesc(String ownerId);

    List<Model> findDistinctByTagsContainingOrderByPublishDateDesc(
            String tag
    );

    @Query("SELECT DISTINCT t FROM Model m JOIN m.tags t ORDER BY t")
    List<String> findAllDistinctTags();
}


