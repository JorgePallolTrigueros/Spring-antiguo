# Portal de novelas · Variante WAR

Proyecto histórico de febrero de 2021 que reúne un catálogo de novelas, capítulos, personajes, galerías, productos y cuentas de usuario. Las pantallas usan Spring MVC y Thymeleaf. Los repositorios de Spring Data JPA gestionan las relaciones entre las fichas.

**Uso educativo local.** La revisión conserva Java 8 como nivel de compilación y Spring Boot 2.4.0 para estudiar la estructura de la época. No despliegues esta versión en Internet ni la conectes a datos reales.

## Qué distingue esta variante

El proyecto genera un WAR. Conserva las entidades en `com.pallol.novela.entities`, dos formularios HTML adicionales en `src/main/webapp` y pruebas de arranque, novelas y cuentas. [primefaces-nuevo](https://github.com/JorgePallolTrigueros/primefaces-nuevo) comparte las vistas principales y buena parte de la lógica, empaqueta un JAR y añade el ejemplo independiente `MainCreate`.

La revisión consolida el conector MySQL, retira los repositorios de versiones preliminares y elimina dependencias sin uso de Groovy, LDAP, OpenID y JUnit 4. La antigua configuración de Groovy impedía cargar el contexto de pruebas. Los dos descriptores de EclipseLink siguen disponibles como referencia histórica, sin credenciales ni generación de tablas.

## Compilar y comprobar

Se ha usado Maven 3.9.16 instalado por separado con JDK 21. Configura `JAVA_HOME` y ejecuta desde la raíz del proyecto

```sh
mvn clean verify
```

La primera compilación descarga dependencias de Maven Central. La anotación de pruebas `@BaseTemporal` fuerza una base H2 independiente en memoria con datos sintéticos. Las pruebas verifican el almacenamiento con BCrypt, el inicio de sesión, el rechazo de cuentas antiguas sin hash, el límite de bytes y los campos admitidos en el alta.

El resultado se encuentra en `target/novelaspring-0.0.1-SNAPSHOT.war`. Las pruebas incluyen la creación, búsqueda por categoría, modificación y eliminación de una novela en memoria.

## Configuración de la aplicación

El proyecto presupone un esquema MySQL existente y carece de una migración completa. Para una revisión manual prepara un esquema aislado con datos ficticios. El arranque normal no genera tablas ni ejecuta scripts de inicialización. La dirección de escucha predeterminada es `127.0.0.1`.

| Variable del proceso | Contenido |
| --- | --- |
| `NOVELA_DB_URL` | URL JDBC para la base aislada, sin el usuario ni la contraseña |
| `NOVELA_DB_USER` | Cuenta de pruebas con permisos mínimos, sin administración del esquema |
| `NOVELA_DB_PASSWORD` | Secreto de esa cuenta, suministrado fuera del repositorio |

## Migración de cuentas y límites

Antes de permitir altas, amplía la columna `contrasena` de la tabla de usuarios a `VARCHAR(255)` en el esquema de pruebas. El alta codifica la clave con BCrypt, coste 12, y admite al menos ocho caracteres y hasta 72 bytes UTF-8. El acceso espera un hash BCrypt válido, sin prefijo adicional. Las filas antiguas con contraseñas en claro quedan bloqueadas y requieren restablecimiento por un canal seguro.

Las revisiones anteriores incluían credenciales de conexión. Rótalas si siguen activas y revisa el historial antes de redistribuir el código. Los cambios locales no eliminan datos de commits anteriores.

Antes de considerar un despliegue habría que migrar Spring Boot y sus dependencias a versiones mantenidas, revisar las autorizaciones de cada operación y sustituir la asignación fija del rol 2 por una política explícita. Sigue pendiente validar el esquema real de MySQL y el recorrido completo de los formularios en el navegador.
