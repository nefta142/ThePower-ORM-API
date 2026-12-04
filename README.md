
# The Power — Proyecto interdisciplinar

## 1. Descripción del sistema

The Power es una aplicación de música desarrollada con React y Vite, Spring Boot y MariaDB. Permite consultar canciones, buscar por título o artista, filtrar por género, registrar usuarios, gestionar perfiles, publicar canciones y asociar varios artistas a una canción. Los archivos MP3 y las imágenes se almacenan en el servidor y sus rutas se registran en la base de datos.

También permite reproducir canciones, añadirlas a favoritos, consultar las canciones más escuchadas y modificar o eliminar las canciones publicadas.

### 1.1. Tecnologías utilizadas

| Tecnología | Utilización |
|---|---|
| Java 21 | Desarrollo del backend. |
| Spring Boot | Creación de la API REST. |
| Hibernate y Spring Data JPA | Mapeo objeto-relacional y acceso a datos. |
| Spring Security | Autenticación y seguridad. |
| MariaDB | Almacenamiento de datos. |
| React | Desarrollo de la interfaz web. |
| Vite | Desarrollo y compilación del frontend. |
| Maven | Gestión de dependencias del backend. |
| Kotlin | Desarrollo de la aplicación Android. |
| Postman | Pruebas de los endpoints de la API. |
| Git y GitHub | Control de versiones. |
| GitHub Projects | Organización y seguimiento de tareas. |

### 1.2. Requisitos y ejecución

Para ejecutar el proyecto es necesario disponer de Java 21, Maven, MariaDB, Node.js y npm.

**Base de datos**

- Crear una base de datos llamada `thepower`.
- Importar el archivo `thepower.sql`.

**Backend**

Configurar la conexión a la base de datos en:

`src/main/resources/application.properties`

Ejecutar el proyecto desde IntelliJ IDEA o mediante:

```bash
mvn spring-boot:run
```

La API se ejecuta en `http://localhost:8080`.

**Frontend**

Desde la carpeta del proyecto React, instalar las dependencias y ejecutar:

```bash
npm install
npm run dev
```

La variable `VITE_API_URL` del archivo `.env` debe apuntar a la dirección de la API.

Para obtener instrucciones más detalladas, consultar el manual de instalación.

## 2. Modelo de datos

### 2.1. Entidad–Relación

![Diagrama E/R](documentacion/Modelo_Entidad_Relación.png)

El sistema relaciona usuarios, artistas, canciones y géneros. Un género agrupa múltiples canciones; un artista puede colaborar en varias canciones y una canción puede tener varios artistas.

Los usuarios pueden añadir canciones a favoritos y realizar reproducciones. Las reproducciones se registran individualmente, permitiendo calcular las canciones más escuchadas.

### 2.2. UML

![Diagrama UML](documentacion/Modelo_UML.png)

El diagrama UML representa las clases del sistema, sus atributos y las relaciones entre ellas. La clase Artista hereda de Usuario, mientras que las clases Colaboracion, Favorito y Reproduccion permiten establecer relaciones entre usuarios, artistas y canciones.

### 2.3. Modelo relacional

![Modelo relacional](documentacion/Modelo_Relacional.png)

El modelo relacional representa la estructura de la base de datos MariaDB. Las entidades se transforman en tablas relacionadas mediante claves primarias y foráneas.

Las tablas `colaboracion` y `favoritos` utilizan claves primarias compuestas para evitar registros duplicados.

### 2.4. Descripción de campos y claves

- **PK:** clave primaria.
- **FK:** clave foránea.
- **NN:** campo obligatorio (NOT NULL).
- **AI:** incremento automático (AUTO_INCREMENT).
- **UQ:** valor único (UNIQUE).

#### Usuario

Almacena los datos de los usuarios registrados en la aplicación.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_usuario | INT | PK, AI | Identificador del usuario. |
| nombre | VARCHAR(50) | NN | Nombre del usuario. |
| apellido1 | VARCHAR(50) | NN | Primer apellido. |
| apellido2 | VARCHAR(50) | NULL | Segundo apellido. |
| nombre_user | VARCHAR(25) | NN, UQ | Nombre de usuario. |
| email | VARCHAR(50) | NN, UQ | Correo electrónico. |
| contrasena | VARCHAR(255) | NN | Contraseña almacenada mediante hash. |
| avatar | VARCHAR(255) | NULL | Ruta de la imagen de perfil. |

#### Artista

Representa a los usuarios que pueden publicar canciones y participar en colaboraciones.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_usuario | INT | PK, FK, NN | Referencia al usuario. |
| descripcion | VARCHAR(250) | NN | Descripción del artista. |

#### Cancion

Almacena la información de las canciones publicadas.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_cancion | INT | PK, AI | Identificador de la canción. |
| titulo | VARCHAR(150) | NN | Título de la canción. |
| audio | VARCHAR(2048) | NN | Ruta del archivo de audio. |
| imagen | VARCHAR(255) | NN | Ruta de la portada. |
| id_genero | INT | FK, NN | Género de la canción. |

#### Genero

Almacena los géneros musicales disponibles.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_genero | INT | PK, AI | Identificador del género. |
| tipo | VARCHAR(50) | NN | Nombre del género. |

#### Colaboracion

Relaciona las canciones con los artistas que participan en ellas.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_usuario | INT | PK, FK, NN | Referencia al artista. |
| id_cancion | INT | PK, FK, NN | Referencia a la canción. |

#### Favoritos

Registra las canciones que cada usuario ha añadido a favoritos.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_usuario | INT | PK, FK, NN | Referencia al usuario. |
| id_cancion | INT | PK, FK, NN | Referencia a la canción. |

#### Reproducciones

Registra individualmente las reproducciones realizadas por los usuarios.

| Campo | Tipo | Restricciones | Descripción |
|---|---|---|---|
| id_reproduccion | INT | PK, AI | Identificador de la reproducción. |
| id_usuario | INT | FK, NN | Usuario que realiza la reproducción. |
| id_cancion | INT | FK, NN | Canción reproducida. |
| fecha_reproduccion | DATETIME(6) | NN | Fecha y hora de la reproducción. |

### 2.5. Relaciones entre tablas

| Tablas | Relación | Descripción |
|---|---|---|
| Usuario – Artista | 1:0..1 | Un usuario puede convertirse en artista. |
| Genero – Cancion | 1:N | Un género puede tener varias canciones. |
| Artista – Cancion | N:M | Varios artistas pueden participar en varias canciones mediante Colaboracion. |
| Usuario – Cancion | N:M | Los usuarios pueden guardar varias canciones mediante Favoritos. |
| Usuario – Reproducciones | 1:N | Un usuario puede realizar varias reproducciones. |
| Cancion – Reproducciones | 1:N | Una canción puede reproducirse varias veces. |

El número de favoritos y reproducciones de una canción se obtiene mediante consultas a las tablas correspondientes, evitando almacenar datos redundantes.


## 3. ORM y acceso a datos

## Clases de entidad y relaciones mapeadas

La aplicación **The Power** utiliza **Spring Data JPA y Hibernate** para gestionar las entidades y sus relaciones con la base de datos MariaDB.

### Entidades

| Entidad | Descripción |
|---|---|
| `Usuario` | Almacena los datos de los usuarios registrados. |
| `Artista` | Representa a los usuarios que publican canciones. |
| `Cancion` | Almacena la información de las canciones, incluyendo título, audio y portada. |
| `Genero` | Contiene los géneros musicales, gestionados mediante CRUD. |
| `Favorito` | Registra las canciones favoritas de cada usuario. |
| `Colaboracion` | Relaciona los artistas que participan en una canción. |
| `Reproduccion` | Registra individualmente las reproducciones de las canciones. |

### Relaciones mapeadas

- **Usuario – Artista:** herencia mediante `@Inheritance(strategy = JOINED)`.
- **Canción – Género:** relación `@ManyToOne`. Cada canción pertenece a un género.
- **Usuario – Canción (Favoritos):** relación muchos a muchos mediante la entidad `Favorito`.
- **Artista – Canción (Colaboraciones):** relación muchos a muchos mediante la entidad `Colaboracion`.
- **Usuario – Reproducción:** relación `@ManyToOne`. Cada reproducción pertenece a un usuario.
- **Canción – Reproducción:** relación `@ManyToOne`. Cada reproducción corresponde a una canción.

Las entidades `Favorito` y `Colaboracion` utilizan **claves primarias compuestas** mediante `@IdClass`.

Las relaciones se gestionan mediante anotaciones JPA como `@Entity`, `@Id`, `@ManyToOne`, `@OneToMany` y `@JoinColumn`.

### Acceso a datos

Los repositorios de Spring Data JPA permiten realizar operaciones de consulta, inserción, modificación y eliminación de datos.

También se utiliza `JdbcTemplate` en determinadas operaciones, como la gestión de colaboradores, para realizar consultas SQL directamente.

## 4. Documentos de uso

- [Manual de instalación](documentacion/Manual_de_Instalación_Neftalí_de_Jesús_Espino_Rodríguez.pdf)
- [Manual de usuario](documentacion/Manual_de_Usuario_Neftalí_de_Jesús_Espino_Rodríguez.pdf)

## 5. PGV — Endpoints de la API

Para cumplir los requisitos de PGV se utiliza la relación de muchos a muchos entre Artista y Cancion mediante la entidad intermedia Colaboracion.

### Endpoints de colaboradores

| Método | Endpoint | Utilización |
|---|---|---|
| GET | `/api/canciones/{idCancion}/colaboradores` | Consultar los artistas de una canción. |
| POST | `/api/canciones/{idCancion}/colaboradores` | Añadir un artista colaborador. |
| PUT | `/api/canciones/{idCancion}/colaboradores/{idArtista}` | Sustituir un colaborador por otro. |
| DELETE | `/api/canciones/{idCancion}/colaboradores/{idArtista}` | Eliminar un colaborador. |

Estos endpoints se encuentran en `ColaboradorController.java` y su lógica se gestiona en `ColaboradorService.java`.

Se utilizan para consultar y gestionar los artistas asociados a las canciones.

Los métodos POST y PUT reciben el nombre de usuario del artista:

```json
{
    "nombreUsuario": "blake"
}
```

### Validaciones

- Comprobar que la canción y el artista existen.
- Evitar colaboradores duplicados.
- Validar el nombre de usuario recibido.
- Comprobar que el usuario tiene permisos sobre la canción.
- Impedir que una canción se quede sin artistas.

### Pruebas en Postman

Los endpoints se comprueban mediante Postman, verificando las operaciones y las validaciones de datos.

| Código HTTP | Descripción |
|---|---|
| 200 | Consulta realizada correctamente. |
| 201 | Colaborador añadido correctamente. |
| 204 | Colaborador modificado o eliminado correctamente. |
| 400 | Datos incorrectos. |
| 403 | Usuario sin permisos. |
| 404 | Canción o artista no encontrado. |
| 409 | Conflicto con los datos existentes. |
