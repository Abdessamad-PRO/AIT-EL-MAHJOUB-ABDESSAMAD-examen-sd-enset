package com.monprojet.chatbotservice.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class TransferTools {

    private final WebClient webClient;

    public TransferTools(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://transferservice").build();
    }

    @Tool(description = "Liste tous les virements")
    public String getAllTransfers() {
        return webClient.get()
                .uri("/api/transfers/queries")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    @Tool(description = "Récupère un virement par son identifiant")
    public String getTransferById(String id) {
        return webClient.get()
                .uri("/api/transfers/queries/{id}", id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
