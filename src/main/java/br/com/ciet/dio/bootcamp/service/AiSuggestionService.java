package br.com.ciet.dio.bootcamp.service;

import org.springframework.stereotype.Service;

@Service
public class AiSuggestionService {

    public String generateTip(String title, String description) {
        String content = (title + " " + description).toLowerCase();
        if (content.contains("spring")) {
            return "Sugestão IA: comece modelando uma API REST com camadas controller, service e repository.";
        }
        if (content.contains("banco") || content.contains("database") || content.contains("sql")) {
            return "Sugestão IA: valide mapeamentos JPA e cubra regras de persistência com testes de integração.";
        }
        if (content.contains("teste")) {
            return "Sugestão IA: combine testes unitários para regra de negócio e testes de integração para fluxos HTTP.";
        }
        return "Sugestão IA: divida o estudo em blocos pequenos e valide cada etapa com um exemplo executável.";
    }
}
