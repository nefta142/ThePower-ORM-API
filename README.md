# The Power — Proyecto interdisciplinar

## 1. Descripción del sistema

The Power es una aplicación de música desarrollada con React y Vite, Spring Boot y MariaDB. Permite consultar canciones, buscar por título o artista, filtrar por género, registrar usuarios, gestionar perfiles, publicar canciones y asociar varios artistas a una canción. Los archivos MP3 y las imágenes se almacenan en el servidor y sus rutas se registran en la base de datos.

## 2. Modelo de datos

### 2.1. Entidad–Relación

![Diagrama E/R](documentacion/Modelo_Entidad_Relación.png)

El sistema relaciona usuarios, artistas, canciones y géneros. Un género agrupa múltiples canciones; un artista puede colaborar en varias canciones y una canción puede tener varios artistas.

### 2.2. UML

![Diagrama UML](documentacion/Modelo_UML.png)


git 
### 2.3. Modelo relacional

![Modelo relacional](documentacion/Modelo_Relacional.png)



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

## 4. Documentos de uso

- [Manual de instalación](documentacion/Manual_de_Instalación_Neftalí_de_Jesús_Espino_Rodríguez.pdf)
- [Manual de usuario](documentacion/Manual_de_Usuario_Neftalí_de_Jesús_Espino_Rodríguez.pdf)
