package app; // Пакет app

// Импорты
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"controller", "dao", "app", "utils"})
public class Main {
    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);
    }
}