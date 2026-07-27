package com.eggchecker.repositorio;

import com.eggchecker.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de acceso a datos para la entidad Cliente.
 *
 * Al extender de JpaRepository, Spring Data JPA genera automaticamente
 * en tiempo de ejecucion la implementacion de las operaciones basicas
 * del CRUD (save, findAll, findById, deleteById, etc.) sin necesidad de
 * escribir sentencias SQL ni codigo JDBC manual: Hibernate se encarga
 * de traducir estas llamadas a las consultas SQL correspondientes.
 *
 * El metodo findByEstado es un "query method": Spring Data JPA
 * interpreta el nombre del metodo y genera la consulta
 * "SELECT * FROM cliente WHERE estado = ?" automaticamente.
 *
 * Evidencia: GA7-220501096-AA3-EV01
 * Autor: Brian Gonzalo Suarez Acevedo
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByEstado(String estado);

    List<Cliente> findByNombreContainingIgnoreCase(String nombre);
}
