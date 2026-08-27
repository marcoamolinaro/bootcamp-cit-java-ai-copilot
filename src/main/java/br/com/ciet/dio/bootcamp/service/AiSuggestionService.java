package br.com.ciet.dio.bootcamp.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AiSuggestionService {

    public String generateTip(String title, String description) {
        Set<String> tokens = Arrays.stream((title + " " + description).toLowerCase().split("[^\\p{L}0-9]+"))
                .filter(token -> !token.isBlank())
                .collect(Collectors.toSet());
        if (tokens.contains("spring")) {
            return "Sugestão IA: comece modelando uma API REST com camadas controller, service e repository.";
        }
        if (tokens.contains("banco") || tokens.contains("database") || tokens.contains("sql")) {
            return "Sugestão IA: valide mapeamentos JPA e cubra regras de persistência com testes de integração.";
        }
        if (tokens.contains("teste") || tokens.contains("test")) {
            return "Sugestão IA: combine testes unitários para regra de negócio e testes de integração para fluxos HTTP.";
        }
        return "Sugestão IA: divida o estudo em blocos pequenos e valide cada etapa com um exemplo executável.";
    }
}
