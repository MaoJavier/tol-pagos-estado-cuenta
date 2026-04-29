## 🧠 Arquitectura

El proyecto está basado en una **arquitectura hexagonal (Ports & Adapters)**, que permite desacoplar la lógica de negocio de las tecnologías externas como la base de datos y el framework web.

---

### Estructura:

- **Domain**
    - Modelo de negocio (`EstadoCuenta`)
    - Puertos (interfaces)

- **Application**
    - Caso de uso (`ConsultarEstadoCuentaService`)

- **Adapters**
    - Entrada: Servlet HTTP (`EstadoCuentaServlet`)
    - Salida: Persistencia en PostgreSQL (`PostgresEstadoCuentaAdapter`)

- **Config**
    - Configuración de conexión y wiring de dependencias

---

### Flujo de ejecución:

Usuario → Servlet → Caso de uso → Puerto → Adapter → Base de datos → Respuesta JSON