package com.ipsaynan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal que arranca la aplicación Spring Boot.
 * Escanea todos los componentes del paquete com.ipsaynan.
 */
@SpringBootApplication
public class IpsAynanApplication {

    public static void main(String[] args) {
        SpringApplication.run(IpsAynanApplication.class, args);
        System.out.println("✅ Aplicación IPS AYNAN Spring Boot iniciada en http://localhost:8080");
    }
}