ForoHub - Challenge Oracle Next Education + Alura Latam
Descripción
ForoHub es una API REST diseñada para replicar el backend de un foro de discusión. Es el corazón de una plataforma donde los usuarios pueden interactuar mediante tópicos, categorizados por cursos, con un sistema de seguridad robusto que garantiza que solo usuarios registrados puedan participar.

Funcionalidades del Proyecto
Gestión de Tópicos (CRUD Completo)
Registrar: Crea nuevos hilos de discusión validando que no existan duplicados (mismo título y mensaje).

Listar: Visualiza todos los tópicos con paginación automática de 10 registros y orden ascendente por fecha.

Filtrar: Búsqueda avanzada por nombre del curso y año específico.

Detallar: Consulta toda la información de un solo tópico mediante su ID.

Actualizar: Modifica el título o el mensaje de tus tópicos existentes.

Eliminar: Borrado físico de registros de la base de datos.

Seguridad y Autenticación
Login: Sistema de autenticación que genera tokens JWT (JSON Web Tokens).

Protección: Todos los endpoints (excepto login y registro de usuarios) requieren un token válido en el header Authorization.

Cifrado: Las contraseñas de los usuarios nunca se guardan en texto plano; usamos BCrypt para encriptarlas.

Estructura de la Base de Datos
El proyecto utiliza Flyway para gestionar las versiones de las tablas:

usuarios: Almacena credenciales y perfiles.

cursos: Categorías de aprendizaje.

topicos: El núcleo del foro.

respuestas: Interacciones de los usuarios.

Cómo empezar
Requisitos previos
Java 17 o superior.

MySQL (Puerto 3307 configurado en application.properties).

Maven.

Configuración
Clona el proyecto y configura tu base de datos en src/main/resources/application.properties:

Properties
spring.datasource.url=jdbc:mysql://localhost:3307/foro_hub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
api.security.secret=tu_clave_secreta_jwt

Pruebas en Insomnia
Para probar la API, sigue este orden:

POST /usuarios: Regístrate como nuevo usuario.

POST /login: Obtén tu token JWT.

Configura el Token: En tus peticiones GET/POST/PUT/DELETE, ve a la pestaña Auth -> Bearer y pega el token.
