package com.eggchecker.servicio;

import com.eggchecker.modelo.Cliente;
import com.eggchecker.repositorio.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Clase de servicio que agrupa la logica de negocio del modulo de
 * Clientes de EggChecker. Actua como intermediaria entre el repositorio
 * (acceso a datos) y el resto de la aplicacion, aplicando el principio
 * de Inversion de Control: esta clase no crea su propia instancia de
 * ClienteRepository, sino que Spring se la inyecta automaticamente
 * mediante @Autowired (Inyeccion de Dependencias).
 *
 * Estandar de codificacion aplicado:
 *  - Nombre de clase en PascalCase terminado en "Service"
 *  - Metodos en camelCase con verbo de accion
 *  - Comentarios explicando el proposito de cada operacion
 *
 * Evidencia: GA7-220501096-AA3-EV01
 * Autor: Brian Gonzalo Suarez Acevedo
 */
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Autowired
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /** CREATE: registra un nuevo cliente en la base de datos. */
    public Cliente registrarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    /** READ: retorna la lista completa de clientes registrados. */
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    /** READ: busca un cliente puntual por su identificador. */
    public Optional<Cliente> buscarClientePorId(Long idCliente) {
        return clienteRepository.findById(idCliente);
    }

    /** UPDATE: actualiza los datos de un cliente existente. */
    public Cliente actualizarCliente(Long idCliente, Cliente datosActualizados) {
        return clienteRepository.findById(idCliente)
                .map(clienteExistente -> {
                    clienteExistente.setNombre(datosActualizados.getNombre());
                    clienteExistente.setUbicacion(datosActualizados.getUbicacion());
                    clienteExistente.setTelefono(datosActualizados.getTelefono());
                    clienteExistente.setEstado(datosActualizados.getEstado());
                    return clienteRepository.save(clienteExistente);
                })
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un cliente con ID " + idCliente));
    }

    /** DELETE: elimina un cliente de la base de datos. */
    public void eliminarCliente(Long idCliente) {
        clienteRepository.deleteById(idCliente);
    }
}
