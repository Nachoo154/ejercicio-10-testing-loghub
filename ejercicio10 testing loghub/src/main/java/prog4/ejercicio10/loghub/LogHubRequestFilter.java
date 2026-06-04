package prog4.ejercicio10.loghub;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class LogHubRequestFilter extends OncePerRequestFilter {
    private final LogHubClient logHubClient;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        Exception error = null;

        try {
            chain.doFilter(request, response);
        } catch (ServletException | IOException | RuntimeException e) {
            error = e;
            throw e;
        } finally {
            int status = error == null ? response.getStatus() : 500;
            String message = request.getMethod() + " " + request.getRequestURI() + " -> " + status;
            logHubClient.send(message, level(status));
        }
    }

    private String level(int status) {
        if (status >= 500) {
            return "ERROR";
        }
        if (status >= 400) {
            return "WARNING";
        }
        return "INFO";
    }
}
