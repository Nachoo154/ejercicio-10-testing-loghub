package prog4.ejercicio10.loghub;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class LogHubClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String url;
    private final Long appId;
    private final String apiKey;

    public LogHubClient(
            @Value("${loghub.url}") String url,
            @Value("${loghub.app-id}") Long appId,
            @Value("${loghub.api-key}") String apiKey
    ) {
        this.url = url;
        this.appId = appId;
        this.apiKey = apiKey;
    }

    @Async
    public void send(String message, String level) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("X-API-KEY", apiKey);
            LogHubLogRequest body = new LogHubLogRequest(message, level, appId);
            restTemplate.postForEntity(url, new HttpEntity<>(body, headers), Void.class);
        } catch (RestClientException ignored) {
            // El proyecto cliente no debe fallar si LogHub no esta disponible.
        }
    }
}
