package org.example.impl.client;

import org.example.impl.dto.randomApi.RandomApiRequest;
import org.example.impl.dto.randomApi.RandomApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;

public class RandomOrgClient {
    private final RestClient restClient;
    private final String apiKey;


    public RandomOrgClient(
            @Value("${randomorg.api.uri}") String uri,
            @Value("${randomorg.api.key}") String apiKey
    ) {
        this.apiKey = apiKey;
        this.restClient = RestClient.builder()
                .baseUrl(uri)
                .build();
    }

    public Integer getRandomNumber() {
        RandomApiRequest randomApiRequest = new RandomApiRequest(apiKey, true, UUID.randomUUID().toString());

        return Objects.requireNonNull(restClient.post()
                        .body(randomApiRequest)
                        .retrieve()
                        .body(RandomApiResponse.class))
                .getNums()
                .getFirst();
    }
}