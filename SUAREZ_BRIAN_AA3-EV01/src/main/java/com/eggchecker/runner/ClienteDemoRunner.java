package com.eggchecker.runner;

import com.eggchecker.modelo.Cliente;
import com.eggchecker.servicio.ClienteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Componente de demostracion que se ejecuta automaticamente al iniciar
 * la aplicacion Spring Boot (gracias a la interfaz CommandLineRunner),
 * ejercitando las cuatro operaciones del CRUD sobre el modulo de
 * Clientes para verificar que la integracion con la base de datos
 * mediante Spring Data JPA / Hibernate funciona correctamente.
 *
 * Evidencia: GA7-220501096-AA3-EV01
 * Autor: Brian Gonzalo Suarez Acevedo
 */
@Component
public class ClienteDemoRunner implements CommandLineRunner {

    private final ClienteService clienteService;

    public ClienteDemoRunner(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n===== DEMO MODULO DE CLIENTES - EGGCHECKER (Spring Boot) =====");

        // CREATE
        Cliente nuevoCliente = new Cliente("Maria Gomez", "Vereda Montecitos", "3001234567", "Activa");
        Cliente clienteGuardado = clienteService.registrarCliente(nuevoCliente);
        System.out.println("Cliente creado: " + clienteGuardado);

        // READ (todos)
        System.out.println("\nListado de clientes:");
        clienteService.listarClientes().forEach(System.out::println);

        // UPDATE
        Cliente datosActualizados = new Cliente("Maria Gomez", "Vereda Montecitos", "3009999999", "Activa");
        Cliente clienteActualizado = clienteService.actualizarCliente(
                clienteGuardado.getIdCliente(), datosActualizados);
        System.out.println("\nCliente actualizado: " + clienteActualizado);

        // DELETE
        clienteService.eliminarCliente(clienteGuardado.getIdCliente());
        System.out.println("\nCliente eliminado. Total clientes restantes: "
                + clienteService.listarClientes().size());
    }
}
