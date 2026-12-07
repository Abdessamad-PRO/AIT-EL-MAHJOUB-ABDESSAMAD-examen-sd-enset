package com.monprojet.chatbotservice.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class CustomerTools {

    private final WebClient webClient;

    public CustomerTools(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://customerservice").build();
    }

    @Tool(description = "Récupère la liste des bénéficiaires d'un client")
    public String getBeneficiaries() {
        return webClient.get()
                .uri("/api/customers/queries")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    @Tool(description = "Récupère les détails d'un bénéficiaire par son identifiant")
    public String getBeneficiaryById(String id) {
        return webClient.get()
                .uri("/api/customers/queries/{id}", id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
