# EggChecker — Módulo de Clientes (Spring Boot + Spring Data JPA / Hibernate)

**Evidencia:** GA7-220501096-AA3-EV01
**Autor:** Brian Gonzalo Suárez Acevedo
**Ficha:** 3134556 — Análisis y Desarrollo de Software
**Proyecto formativo:** EggChecker

## Framework seleccionado y justificación

Se seleccionó **Spring Boot** junto con **Spring Data JPA** (que utiliza **Hibernate**
como proveedor de persistencia) para la codificación de este módulo, con base en el
componente formativo "Frameworks para construcción de aplicaciones con JAVA".

- **Spring Boot** simplifica la configuración del proyecto, evita archivos XML
  extensos y permite ejecutar la aplicación de forma independiente (`.jar`).
- **Spring Data JPA** genera automáticamente la implementación del CRUD a partir
  de una interfaz (`ClienteRepository`), sin necesidad de escribir sentencias SQL
  manuales, aplicando el principio de Inversión de Control (IoC) e Inyección de
  Dependencias (DI) estudiados en el material de Spring.
- **Hibernate** actúa por debajo como motor ORM: mapea la clase `Cliente`
  (anotada con `@Entity`, `@Table`, `@Column`) hacia la tabla `cliente` de MySQL,
  tal como se describe en el material de estudio de Hibernate.

## Estructura del proyecto

```
EggChecker-Clientes-Spring/
├── pom.xml
├── src/main/java/com/eggchecker/
│   ├── EggcheckerApplication.java     -> Clase principal (@SpringBootApplication)
│   ├── modelo/Cliente.java            -> Entidad JPA/Hibernate
│   ├── repositorio/ClienteRepository.java -> Spring Data JPA (CRUD automático)
│   ├── servicio/ClienteService.java   -> Lógica de negocio (Inyección de Dependencias)
│   └── runner/ClienteDemoRunner.java  -> Demo del CRUD al iniciar la app
├── src/main/resources/
│   └── application.properties         -> Configuración de conexión (equivalente a hibernate.cfg.xml)
└── README.md
```

## Estándar de codificación aplicado

| Elemento | Convención | Ejemplo |
|---|---|---|
| Clases | PascalCase | `Cliente`, `ClienteService`, `ClienteRepository` |
| Métodos | camelCase con verbo de acción | `registrarCliente`, `listarClientes` |
| Variables | camelCase | `idCliente`, `clienteGuardado` |
| Paquetes | minúsculas por capa | `modelo`, `repositorio`, `servicio`, `runner` |
| Anotaciones JPA/Hibernate | `@Entity`, `@Table`, `@Column`, `@Id` | Sobre la clase `Cliente` |
| Inyección de dependencias | `@Autowired` / constructor | En `ClienteService` |
| Comentarios | Javadoc en cada clase | Explican propósito y framework aplicado |

## Cómo ejecutar

1. Tener MySQL instalado y la base de datos `eggchecker_db` creada (ver evidencia AA2-EV01).
2. Ajustar usuario y clave en `src/main/resources/application.properties`.
3. Compilar y ejecutar:

```bash
mvn clean compile
mvn spring-boot:run
```

Al arrancar, `ClienteDemoRunner` ejecuta automáticamente una demostración completa
del CRUD (crear, listar, actualizar y eliminar un cliente) e imprime el resultado
en consola — esto sirve como evidencia funcional del framework aplicado.

> **Nota:** `spring.jpa.hibernate.ddl-auto=update` hace que Hibernate cree o
> actualice automáticamente la tabla `cliente` a partir de la entidad, por lo que
> no es obligatorio ejecutar el script `eggchecker_bd.sql` de la evidencia AA2
> antes de correr este módulo (aunque puedes seguir usando la misma base de datos).

## Control de versiones

Proyecto desarrollado dentro del repositorio de EggChecker, usando Git y GitHub
(ver evidencias GA7-220501096-AA1-EV03, EV04 y EV05).

Enlace del repositorio: **[COMPLETAR CON TU URL DE GITHUB]**
