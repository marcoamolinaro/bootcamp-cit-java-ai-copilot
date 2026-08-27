package br.com.ciet.dio.bootcamp.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AiSuggestionServiceTest {

    private final AiSuggestionService service = new AiSuggestionService();

    @Test
    void shouldReturnSpringSpecificTip() {
        String tip = service.generateTip("Spring Boot", "Criar API");

        assertThat(tip).contains("API REST");
    }

    @Test
    void shouldReturnTestSpecificTipForEnglishKeyword() {
        String tip = service.generateTip("Unit test strategy", "MockMvc and JUnit");

        assertThat(tip).contains("testes unitários");
    }
}
