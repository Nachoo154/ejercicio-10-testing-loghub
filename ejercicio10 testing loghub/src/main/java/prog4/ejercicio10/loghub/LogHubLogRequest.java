package prog4.ejercicio10.loghub;

public record LogHubLogRequest(String message, String logLevel, Long appId) {
}