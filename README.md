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

## Proyecto desplegado en VPS

La aplicación se encuentra publicada en un servidor VPS y puede accederse desde el siguiente enlace:

**URL principal:**
<http://68.183.115.226:8083/mjmn_act3/artistas>

### Rutas principales

- Artistas:
  <http://68.183.115.226:8083/mjmn_act3/artistas>

- Canciones:
  <http://68.183.115.226:8083/mjmn_act3/canciones>

---


## Lista de artistas

<p align="center">
<img src="img/artistas-lista.png" width="850">
</p>

---

## Registrar un artista

<p align="center">
<img src="img/artista-nuevo.png" width="700">
</p>

---

## Editar un artista

<p align="center">
<img src="img/artista-editar.png" width="700">
</p>

---

## Confirmación para eliminar un artista

<p align="center">
<img src="img/artista-eliminar.png" width="500">
</p>

---

## Lista de canciones

<p align="center">
<img src="img/canciones-lista.png" width="850">
</p>

---

## Registrar una canción

<p align="center">
<img src="img/cancion-nueva.png" width="700">
</p>

---

## Editar una canción

<p align="center">
<img src="img/cancion-editar.png" width="700">
</p>

---

## Confirmación para eliminar una canción

<p align="center">
<img src="img/cancion-eliminar.png" width="500">
</p>

---

## Relación entre artistas y canciones

En esta imagen se puede observar que las canciones muestran el nombre del artista correspondiente, demostrando que la relación entre ambas entidades funciona correctamente.

<p align="center">
<img src="img/relacion.png" width="850">
</p>

---

## Base de datos

### Tabla Artista

<p align="center">
<img src="img/mysql-artista.png" width="850">
</p>

---

### Tabla Canción

<p align="center">
<img src="img/mysql-cancion.png" width="850">
</p>

---

# Conclusión

Con esta actividad reforcé el uso de Spring Boot para desarrollar aplicaciones web utilizando una estructura organizada por capas.

Aprendí cómo relacionar entidades mediante JPA, trabajar con operaciones CRUD conectadas a una base de datos real y mostrar la información de forma más clara utilizando Thymeleaf y Bootstrap.

Además, comprendí la importancia de mantener el proyecto ordenado para facilitar su mantenimiento y hacer que cada parte tenga una función específica dentro de la aplicación.
