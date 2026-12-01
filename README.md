# 🛒 ETalent Store API

### RESTful API para la gestión de una tienda online

[![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk\&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F?logo=springboot\&logoColor=white)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven\&logoColor=white)](https://maven.apache.org/)
[![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql\&logoColor=white)](https://www.mysql.com/)
[![JPA](https://img.shields.io/badge/JPA-Hibernate-blue)](https://spring.io/projects/spring-data-jpa)
[![API](https://img.shields.io/badge/API-REST-005571)](https://restfulapi.net/)

---

## 📌 Descripción

**ETalent Store API** es una aplicación backend desarrollada en Java utilizando Spring Boot, Maven y Spring Data JPA, con persistencia de datos en una base de datos MySQL.

El proyecto consiste en una API REST para administrar las operaciones principales de una tienda, permitiendo gestionar productos, categorías y órdenes (pedidos).

Cada entidad cuenta con operaciones CRUD (*Create, Read, Update, Delete*), exponiendo sus funcionalidades mediante controladores REST que permiten interactuar con los recursos de la aplicación.

El objetivo es proporcionar una solución organizada, escalable y mantenible para la gestión de información de un comercio, aplicando tecnologías ampliamente utilizadas en el desarrollo de aplicaciones empresariales.

## 🚀 Funcionalidades principales

La API contempla tres módulos principales:

### 📦 Productos

Gestión integral del catálogo de productos.

* Crear nuevos productos.
* Consultar productos registrados.
* Obtener información de un producto específico.
* Actualizar los datos de un producto.
* Eliminar productos.
* Gestionar la información asociada a las categorías.

### 🗂️ Categorías

Administración de las categorías que permiten organizar los productos.

* Crear categorías.
* Consultar todas las categorías.
* Obtener una categoría por identificador.
* Actualizar categorías existentes.
* Eliminar categorías.

### 🛍️ Órdenes (Pedidos)

Gestión de las órdenes generadas en la tienda.

* Registrar nuevas órdenes.
* Consultar las órdenes existentes.
* Obtener el detalle de una orden.
* Actualizar órdenes.
* Eliminar órdenes.

Cada módulo dispone de su correspondiente controlador para exponer las operaciones disponibles a través de la API.

## 🧰 Tecnologías utilizadas

| Tecnología           | Descripción                            |
| -------------------- | -------------------------------------- |
| Java 17              | Lenguaje de programación               |
| Spring Boot 4.1.1    | Framework para desarrollo backend      |
| Spring Web MVC       | Desarrollo de servicios REST           |
| Spring Data JPA      | Persistencia y acceso a datos          |
| Hibernate            | ORM para el mapeo objeto-relacional    |
| MySQL                | Sistema de gestión de base de datos    |
| MySQL Connector/J    | Driver de conexión a MySQL             |
| Maven                | Gestión de dependencias y construcción |
| Lombok               | Reducción de código repetitivo         |
| Spring Boot DevTools | Herramientas de desarrollo             |

## 🏗️ Arquitectura

La aplicación está desarrollada siguiendo el enfoque de una API REST, utilizando Spring Boot para la exposición de servicios y JPA para la persistencia de información.

La solución contempla los siguientes componentes:

* **Controllers:** reciben las solicitudes HTTP y exponen las operaciones de cada entidad.
* **Entities:** representan los objetos del dominio y su correspondencia con las tablas de la base de datos.
* **Repositories:** permiten realizar las operaciones de acceso y persistencia mediante Spring Data JPA.
* **Database:** almacena la información de productos, categorías y órdenes mediante MySQL.

## 📋 Requisitos previos

Para ejecutar el proyecto localmente se necesita:

* JDK 17 o superior.
* Apache Maven (opcional, se incluye Maven Wrapper).
* MySQL Server.
* Git.
* IDE recomendado: IntelliJ IDEA, Eclipse o Visual Studio Code.

## ⚙️ Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/ClauJulian/java_etalent.git
```

Ingresar al directorio:

```bash
cd java_etalent
```

### 2. Configurar la base de datos

Crear una base de datos en MySQL:

```sql
CREATE DATABASE etalent_db;
```

Configurar los parámetros de conexión en el archivo `application.properties` o `application.yml` de Spring Boot.

Ejemplo de configuración:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/etalent_db
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

> **Importante:** Reemplazar las credenciales por las correspondientes a la instalación local de MySQL. Para ambientes productivos se recomienda utilizar variables de entorno y una estrategia controlada de migraciones de base de datos.

### 3. Compilar el proyecto

Utilizando Maven:

```bash
mvn clean install
```

O mediante el Maven Wrapper incluido en el repositorio:

**Windows:**

```bash
mvnw.cmd clean install
```

**Linux / macOS:**

```bash
./mvnw clean install
```

### 4. Ejecutar la aplicación

Con Maven:

```bash
mvn spring-boot:run
```

O utilizando el Maven Wrapper:

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

Una vez iniciada correctamente, la API estará disponible en:

```text
http://localhost:8080
```

## 🔗 Operaciones de la API

La aplicación dispone de operaciones REST para administrar sus tres recursos principales.

| Método HTTP | Operación  | Descripción                 |
| ----------- | ---------- | --------------------------- |
| POST        | Create     | Crear un recurso            |
| GET         | Read       | Consultar recursos          |
| GET         | Read by ID | Consultar un recurso por ID |
| PUT         | Update     | Actualizar un recurso       |
| DELETE      | Delete     | Eliminar un recurso         |

Estas operaciones se encuentran implementadas para:

* Productos.
* Categorías.
* Órdenes.

Las rutas y los formatos específicos de cada endpoint se definen en los respectivos controladores de la aplicación.

## 🧪 Pruebas de la API

Los servicios REST pueden probarse utilizando herramientas como:

* [Postman](https://www.postman.com/)
* [Insomnia](https://insomnia.rest/)
* [cURL](https://curl.se/)

Estas herramientas permiten ejecutar solicitudes HTTP, enviar datos JSON y verificar las respuestas de cada operación CRUD.

## 🔮 Posibles mejoras

Algunas funcionalidades que podrían incorporarse en futuras versiones:

* Documentación interactiva mediante Swagger / OpenAPI.
* Validaciones de datos mediante Bean Validation.
* Manejo centralizado de excepciones.
* Implementación de DTOs para solicitudes y respuestas.
* Paginación y ordenamiento de resultados.
* Autenticación y autorización mediante Spring Security.
* Pruebas automatizadas de integración.
* Migraciones de base de datos con Flyway o Liquibase.
* Dockerización de la aplicación.

## 👨‍💻 Autor

**ClauJulian**

Proyecto desarrollado con Java, Spring Boot, Maven y MySQL.

🔗 **Repositorio GitHub:**

[github.com/ClauJulian/java_etalent](https://github.com/ClauJulian/java_etalent)

---

<p align="center">
  <strong>ETalent Store API</strong><br>
  Backend Development · Java · Spring Boot · MySQL
</p>

<p align="center">
  <sub>Desarrollado con ☕ Java y Spring Boot.</sub>
</p>
