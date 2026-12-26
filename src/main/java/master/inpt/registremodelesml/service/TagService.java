package master.inpt.registremodelesml.service;

import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.repository.ModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {

    private final ModelRepository modelRepository;

    public List<String> getAllTags() {
        return modelRepository.findAllDistinctTags();
    }
}
