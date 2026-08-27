package br.com.ciet.dio.bootcamp.repository;

import br.com.ciet.dio.bootcamp.model.StudyTopic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyTopicRepository extends JpaRepository<StudyTopic, Long> {
}
