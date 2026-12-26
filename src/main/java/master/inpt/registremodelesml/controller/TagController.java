package master.inpt.registremodelesml.controller;


import lombok.RequiredArgsConstructor;
import master.inpt.registremodelesml.service.TagService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    public List<String> getAll() {
        return tagService.getAllTags();
    }
}
