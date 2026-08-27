package br.com.ciet.dio.bootcamp.controller;

import br.com.ciet.dio.bootcamp.dto.AiTipResponse;
import br.com.ciet.dio.bootcamp.dto.CreateStudyTopicRequest;
import br.com.ciet.dio.bootcamp.dto.StudyTopicResponse;
import br.com.ciet.dio.bootcamp.service.StudyTopicService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/topics")
public class StudyTopicController {

    private final StudyTopicService service;

    public StudyTopicController(StudyTopicService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudyTopicResponse create(@RequestBody @Valid CreateStudyTopicRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<StudyTopicResponse> list() {
        return service.list();
    }

    @GetMapping("/{id}/ai-tip")
    public AiTipResponse aiTip(@PathVariable Long id) {
        return service.getAiTip(id);
    }
}
