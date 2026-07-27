package com.eggchecker.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Entidad JPA que representa un cliente del sistema EggChecker.
 * Corresponde al modulo de "Gestion de Clientes" definido en el diseno
 * de la aplicacion (evidencia GA6-220501096-AA3-EV02).
 *
 * Framework aplicado: Spring Data JPA sobre Hibernate.
 *  - @Entity indica que esta clase sera mapeada a una tabla.
 *  - @Table(name = "cliente") especifica el nombre de la tabla en la BD.
 *  - @Id + @GeneratedValue definen la llave primaria autoincremental.
 *  - @Column mapea cada atributo con su columna correspondiente.
 *  - @NotBlank aplica validacion de Bean (hibernate-validator) para
 *    impedir que se guarden clientes sin nombre o ubicacion.
 *
 * Estandar de codificacion aplicado:
 *  - Nombre de clase en PascalCase (Cliente)
 *  - Atributos privados en camelCase
 *  - Metodos get/set en camelCase
 *
 * Evidencia: GA7-220501096-AA3-EV01
 * Autor: Brian Gonzalo Suarez Acevedo
 */
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    @NotBlank(message = "El nombre del cliente es obligatorio")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La ubicacion del cliente es obligatoria")
    @Column(name = "ubicacion", nullable = false, length = 150)
    private String ubicacion;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado = "Activa";

    public Cliente() {
        // Constructor vacio requerido por JPA/Hibernate
    }

    public Cliente(String nombre, String ubicacion, String telefono, String estado) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.telefono = telefono;
        this.estado = estado;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "ID: " + idCliente
                + " | Nombre: " + nombre
                + " | Ubicacion: " + ubicacion
                + " | Telefono: " + telefono
                + " | Estado: " + estado;
    }
}
