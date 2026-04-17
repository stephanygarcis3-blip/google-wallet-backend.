package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.io.InputStream;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/probar-llave")
    public String probarLlave() {
        try {
            // Esto busca el archivo que subiste antes
            InputStream keyStream = getClass().getResourceAsStream("/servicioacount.json");
            if (keyStream != null) {
                return "✅ ¡Éxito! El servidor encontró tu llave 'servicioacount.json'.";
            } else {
                return "❌ Error: No se encontró el archivo en src/main/resources/";
            }
        } catch (Exception e) {
            return "❌ Error al leer la llave: " + e.getMessage();
        }
    }
}
