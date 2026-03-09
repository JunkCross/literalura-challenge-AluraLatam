# LiterAlura

LiterAlura es una aplicación de consola en Java que utiliza la API de Gutendex para catalogar libros. La aplicación permite a los usuarios buscar libros por título, listar libros y autores registrados, listar autores vivos en un año determinado y listar libros por idioma.

## Características

- Búsqueda de libros por título en la API de Gutendex.
- Persistencia de libros y autores en una base de datos PostgreSQL.
- Listado de libros y autores registrados.
- Listado de autores vivos en un año determinado.
- Listado de libros por idioma.

## Stack Tecnológico

- Java 17
- Spring Boot 3.2.3
- Spring Data JPA
- PostgreSQL
- Maven
- Jackson

## Configuración

1. **Clona el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/literalura.git
   ```

2. **Configura la base de datos:**
   - Asegúrate de tener **PostgreSQL** instalado en tu computadora. Si no lo tienes, puedes descargarlo [aquí](https://www.postgresql.org/download/).
   - Durante la instalación, se instalará una herramienta llamada **pgAdmin 4**, búscala en tu menú de inicio y ábrela.
   - **Pasos para crear la base de datos en pgAdmin 4:**
     1. Al abrir pgAdmin, te pedirá la contraseña "Master" que configuraste al instalar (o la de tu servidor).
     2. En el panel izquierdo, despliega la opción **Servers**.
     3. Haz clic derecho sobre **Databases**.
     4. Selecciona **Create** -> **Database...**.
     5. En la pestaña "General", escribe el nombre: `literalura`.
     6. Haz clic en **Save**.
   - Abre el archivo `src/main/resources/application.properties` y asegúrate de que tu contraseña coincida:
     ```properties
     spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
     spring.datasource.username=postgres
     spring.datasource.password=admin
     ```

## Ejecución

Puedes ejecutar la aplicación de dos maneras:

### 1. Desde tu IDE

- Abre el proyecto en tu IDE (por ejemplo, IntelliJ IDEA o Eclipse).
- Ejecuta la clase `LiteraluraApplication`.

### 2. Desde la línea de comandos con Maven

- Navega al directorio raíz del proyecto.
- Ejecuta el siguiente comando:
  ```bash
  mvn spring-boot:run
  ```

## Estructura del Proyecto

- `src/main/java/com/example/literalura`:
  - `LiteraluraApplication.java`: Clase principal de la aplicación Spring Boot.
  - `principal`: Contiene la clase `Principal` que maneja la interacción con el usuario.
  - `model`: Contiene las entidades JPA `Autor` y `Libro`.
  - `repository`: Contiene las interfaces de Spring Data JPA `AutorRepository` y `LibroRepository`.
  - `service`: Contiene la lógica de negocio, incluyendo `LibroService`, `ConsumoAPI` y `ConvierteDatos`.
  - `dto`: Contiene los Data Transfer Objects (`Datos`, `DatosLibro`, `DatosAutor`) para mapear la respuesta de la API.
- `src/main/resources`:
  - `application.properties`: Archivo de configuración de la aplicación.
- `pom.xml`: Archivo de configuración de Maven que define las dependencias del proyecto.
