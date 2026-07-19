<div align="center">

# Act3. CRUD en Spring Boot y Relaciones

## Tecnológico Nacional de México
## Instituto Tecnológico de Oaxaca

### Programación Web

**Docente:** Mtra. Adelina Martínez Nieto

**Alumna:** Mendoza Jimenez Melody Nathalie

**No. de Control:** 23161034

</div>

---

# Descripción

En esta actividad desarrollé una aplicación web para administrar una **Biblioteca Musical Mexicana**.

El sistema permite registrar artistas y sus canciones mediante una relación entre ambas entidades. También es posible crear, consultar, editar y eliminar información desde una interfaz sencilla y amigable, manteniendo todos los cambios almacenados en la base de datos.

Durante el desarrollo utilicé Spring Boot para la lógica del proyecto, Thymeleaf para las vistas, Bootstrap para el diseño y MySQL como gestor de base de datos.

---

# Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Thymeleaf
- Bootstrap 5
- MySQL
- Maven
- Visual Studio Code

---

# Estructura del proyecto

El proyecto quedó organizado por capas para mantener un mejor orden del código.

- Model
- Repository
- Service
- Controller
- Templates
- Static

---

# Entidades

Las entidades utilizadas fueron:

- Artista
- Canción

Se implementó una relación **Uno a Muchos (OneToMany)** y **Muchos a Uno (ManyToOne)**.

Esto permite que un artista pueda tener varias canciones, mientras que cada canción pertenece únicamente a un artista.

---

# Funcionalidades

El sistema permite realizar correctamente las siguientes operaciones:

- Registrar artistas.
- Registrar canciones.
- Consultar la información almacenada.
- Editar registros.
- Eliminar registros con confirmación mediante SweetAlert2.
- Visualizar la relación entre artistas y canciones.

---

# Conclusión

Con esta actividad reforcé el uso de Spring Boot para desarrollar aplicaciones web utilizando una estructura organizada por capas.

Aprendí cómo relacionar entidades mediante JPA, trabajar con operaciones CRUD conectadas a una base de datos real y mostrar la información de forma más clara utilizando Thymeleaf y Bootstrap.

Además, comprendí la importancia de mantener el proyecto ordenado para facilitar su mantenimiento y hacer que cada parte tenga una función específica dentro de la aplicación.
