package br.com.ciet.dio.bootcamp.service;

import br.com.ciet.dio.bootcamp.dto.AiTipResponse;
import br.com.ciet.dio.bootcamp.dto.CreateStudyTopicRequest;
import br.com.ciet.dio.bootcamp.dto.StudyTopicResponse;
import br.com.ciet.dio.bootcamp.model.StudyTopic;
import br.com.ciet.dio.bootcamp.repository.StudyTopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class StudyTopicService {

    private final StudyTopicRepository repository;
    private final AiSuggestionService aiSuggestionService;

    public StudyTopicService(StudyTopicRepository repository, AiSuggestionService aiSuggestionService) {
        this.repository = repository;
        this.aiSuggestionService = aiSuggestionService;
    }

    @Transactional
    public StudyTopicResponse create(CreateStudyTopicRequest request) {
        StudyTopic saved = repository.save(new StudyTopic(request.title(), request.description()));
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<StudyTopicResponse> list() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public AiTipResponse getAiTip(Long topicId) {
        StudyTopic topic = repository.findById(topicId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Topic not found"));

        String tip = aiSuggestionService.generateTip(topic.getTitle(), topic.getDescription());
        return new AiTipResponse(topic.getId(), tip);
    }

    private StudyTopicResponse toResponse(StudyTopic topic) {
        return new StudyTopicResponse(topic.getId(), topic.getTitle(), topic.getDescription());
    }
}
