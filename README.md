# apiuser

Microservicio encargado de gestionar los usuarios de la **Plataforma de Prevención de Incendios** — Municipalidad Valle del Sol. Maneja el registro, autenticación y administración de usuarios con roles ADMIN y CLIENTE.

---

## Tecnologías utilizadas

- Java 21
- Spring Boot 3.5
- Spring Data JPA + Hibernate
- PostgreSQL 18
- Maven
- BCrypt (encriptación de contraseñas)

---

## Requisitos previos

- Java 21 instalado
- PostgreSQL corriendo en puerto 5432
- Base de datos `incendio` creada con usuario `incendio`
- Maven instalado

---

## Configuración

Editar `src/main/resources/application.properties`:

```properties
spring.application.name=apiuser
server.port=8081
spring.datasource.url=jdbc:postgresql://localhost:5432/incendio
spring.datasource.username=incendio
spring.datasource.password=123
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.hibernate.ddl-auto=update
```

---

## Instalación y ejecución

```bash
# Clonar el repositorio
git clone https://github.com/VicenteAndres03/Incendios.git

# Entrar a la carpeta
cd apiuser

# Compilar
mvn clean install

# Ejecutar
mvn spring-boot:run
```

El servicio quedará disponible en `http://localhost:8081`

---

## Endpoints disponibles

### Registrar usuario
```
POST http://localhost:8081/apiuser/guardar
```
Body:
```json
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "rut": "12345678-9",
  "telefono": "+56912345678",
  "correo": "juan@test.com",
  "password": "123456",
  "rol": "CLIENTE"
}
```
Respuesta:
```json
"se guardo el usuario con id: 1"
```

### Iniciar sesión
```
POST http://localhost:8081/apiuser/login
```
Body:
```json
{
  "correo": "juan@test.com",
  "password": "123456"
}
```
Respuesta:
```json
"OK:CLIENTE:Juan"
```

### Obtener todos los usuarios
```
GET http://localhost:8081/apiuser/usuarios
```
Respuesta de ejemplo:
```json
[
  {
    "id": 1,
    "nombre": "Juan",
    "apellido": "Pérez",
    "rut": "12345678-9",
    "telefono": "+56912345678",
    "correo": "juan@test.com",
    "rol": "CLIENTE"
  }
]
```

---

## Roles disponibles

| Rol | Descripción |
|-----|-------------|
| CLIENTE | Usuario normal, puede reportar incendios y usar el sistema Estoy Bien |
| ADMIN | Accede al panel de administración, ve todos los reportes y usuarios |

Para crear un administrador, ejecutar en PostgreSQL:
```sql
UPDATE usuario SET rol = 'ADMIN' WHERE correo = 'tu@correo.com';
```

---

## Ejecución de pruebas

```bash
mvn test
```

---

## Estructura del proyecto

```
apiuser/
├── src/
│   ├── main/
│   │   ├── java/apiuser/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── dto/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```
