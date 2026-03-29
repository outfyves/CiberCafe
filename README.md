# Sistema de Gestión CiberCafe
## Evidencia GA7-220501096-AA2-EV01

---

### Descripción
Sistema de gestión para un cibercafé desarrollado en Java con conexión a MySQL mediante JDBC.  
Permite gestionar clientes, equipos y sesiones de uso con operaciones CRUD completas.

---

### Estructura del proyecto

```
CiberCafe/
├── pom.xml                          ← Dependencias Maven (mysql-connector-java)
├── sql/
│   └── cibercafe_db.sql             ← Script de base de datos
├── REPOSITORIO.md                   ← Instrucciones Git + enlace repositorio
└── src/
    └── cibercafe/
        ├── conexion/
        │   └── ConexionBD.java      ← Conexión JDBC a MySQL
        ├── modelo/
        │   └── Cliente.java         ← Clase modelo / entidad
        ├── dao/
        │   └── ClienteDAO.java      ← CRUD completo con PreparedStatement
        └── gui/
            ├── VentanaPrincipal.java ← Menú principal Swing
            └── FormClientes.java    ← Formulario CRUD con JTable
```

---

### Requisitos previos

- JDK 11 o superior
- NetBeans IDE (recomendado) o cualquier IDE con soporte Maven
- XAMPP con MySQL activo

---

### Configuración de la base de datos

1. Inicia XAMPP y activa el servicio **MySQL**
2. Abre **phpMyAdmin** (http://localhost/phpmyadmin)
3. Importa el archivo `sql/cibercafe_db.sql`

---

### Ejecución en NetBeans

1. `File → Open Project` → seleccionar la carpeta `CiberCafe`
2. Clic derecho en el proyecto → `Build` (descarga dependencias Maven)
3. Ejecutar `VentanaPrincipal.java` como clase principal

---

### Operaciones CRUD implementadas

| Operación | Método DAO           | Descripción                          |
|-----------|----------------------|--------------------------------------|
| Insertar  | `insertar()`         | Registra un nuevo cliente            |
| Consultar | `consultarTodos()`   | Lista todos los clientes             |
| Actualizar| `actualizar()`       | Modifica datos de un cliente         |
| Eliminar  | `eliminar()`         | Borra un cliente por ID              |

---

### Estándares de codificación aplicados

- **Paquetes**: minúsculas (`cibercafe.dao`, `cibercafe.modelo`, etc.)
- **Clases**: PascalCase (`ClienteDAO`, `ConexionBD`)
- **Métodos**: camelCase (`insertar`, `consultarTodos`, `cargarTabla`)
- **Variables**: camelCase (`idCliente`, `txtNombre`, `modeloTabla`)
- **Constantes**: MAYÚSCULAS_CON_GUION (`SQL_INSERTAR`, `URL`)

---

### Tecnologías

- Java 11 + Swing
- JDBC (Java Database Connectivity)
- MySQL 8 vía XAMPP
- Maven (gestión de dependencias)
- Git (control de versiones)
