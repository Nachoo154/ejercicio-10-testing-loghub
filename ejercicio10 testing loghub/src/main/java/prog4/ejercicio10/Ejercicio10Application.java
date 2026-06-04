package prog4.ejercicio10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class Ejercicio10Application {
    public static void main(String[] args) {
        SpringApplication.run(Ejercicio10Application.class, args);
    }
}
