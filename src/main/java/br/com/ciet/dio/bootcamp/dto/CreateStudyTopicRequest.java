package br.com.ciet.dio.bootcamp.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateStudyTopicRequest(
        @NotBlank String title,
        @NotBlank String description
) {
}
