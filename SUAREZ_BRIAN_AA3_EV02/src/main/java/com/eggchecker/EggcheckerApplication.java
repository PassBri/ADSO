package com.eggchecker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de arranque de la aplicacion Spring Boot del proyecto
 * EggChecker. La anotacion @SpringBootApplication habilita el escaneo
 * automatico de componentes (@Component, @Service, @Repository) dentro
 * del paquete com.eggchecker y sus subpaquetes, y activa la
 * configuracion automatica de Spring Boot (incluyendo Hibernate como
 * proveedor de JPA a partir de las propiedades definidas en
 * application.properties).
 *
 * Evidencia: GA7-220501096-AA3-EV01
 * Autor: Brian Gonzalo Suarez Acevedo
 */
@SpringBootApplication
public class EggcheckerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EggcheckerApplication.class, args);
    }
}
