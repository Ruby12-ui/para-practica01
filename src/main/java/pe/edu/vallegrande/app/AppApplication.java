package pe.edu.vallegrande.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Clase principal: desde aquí arranca todo el backend. */
@SpringBootApplication
public class AppApplication {
    /** Inicia Spring Boot y el servidor web en el puerto 8080. */
    public static void main(String[] args) {
        SpringApplication.run(AppApplication.class, args);
    }
}
