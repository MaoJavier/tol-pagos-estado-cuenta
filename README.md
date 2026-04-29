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

---

## 🧪 Evidencias de funcionamiento

El sistema fue probado directamente desde el navegador.

### ✔ Caso exitoso (consulta válida)

http://localhost:8080/tol-pagos/estado-cuenta?codigo=12345&documento=10001

📸 Evidencia:

![Respuesta correcta](docs/funcionamiento-ok.png)

---

### ❌ Caso con error (datos inválidos o vacíos)

http://localhost:8080/tol-pagos/estado-cuenta?codigo=&documento=1000

📸 Evidencia:

![Respuesta con error](docs/funcionamiento-error.png)

---

## 📌 Notas de ejecución

- El servicio responde en formato JSON.
- Se valida la información de entrada (código y documento).
- Se manejan errores controlados y errores internos del sistema.
- El proyecto fue probado directamente desde el navegador.
- Arquitectura basada en Ports & Adapters (Hexagonal ligera).

---