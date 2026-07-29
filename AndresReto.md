# Taller de Formación - API REST con Spring Boot
## Aprendiz: Andrés

## Objetivo

Desarrollar una API REST utilizando Spring Boot aplicando arquitectura en capas, persistencia con PostgreSQL, DTOs, MapStruct y manejo de relaciones entre entidades.

Además del CRUD, deberá implementarse un caso de uso donde un único endpoint permita registrar información correspondiente a dos entidades diferentes.

---

# Tecnologías obligatorias

- Ubuntu
- Java 21
- IntelliJ IDEA Community
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Gradle
- MapStruct
- Lombok
- Postman
- Git

---

# Preparación del ambiente

Instalar desde el Centro de Aplicaciones de Ubuntu:

- IntelliJ IDEA Community
- PostgreSQL
- Postman

Verificar:

- Java
- PostgreSQL
- Git

---

# Proyecto

Crear una API REST para administrar personas y sus direcciones.

---

# Modelo

## Person

| Campo | Tipo |
|--------|------|
| id | Long |
| name | String |
| email | String |
| phone | String |

---

## Address

| Campo | Tipo |
|--------|------|
| id | Long |
| city | String |
| department | String |
| street | String |

Una persona tendrá una dirección.

---

# Base de datos

Crear una base de datos llamada

training_db

Las tablas deberán ser generadas automáticamente por JPA.

---

# Arquitectura

Debe implementarse arquitectura en capas.

```
controller
service
repository
entity
dto
mapper
config
exception
```

---

# DTO

Utilizar DTOs separados para lectura y escritura.

Ejemplo:

```
PersonDTO
PersonInput

AddressDTO
AddressInput
```

---

# Mapper

Utilizar MapStruct.

Debe existir un mapper por entidad.

```
PersonMapper
AddressMapper
```

---

# CRUD

Implementar CRUD completo para Person.

## Crear

POST

```
/persons
```

---

## Obtener todos

GET

```
/persons
```

---

## Obtener por id

GET

```
/persons/{id}
```

---

## Actualizar

PUT

```
/persons/{id}
```

---

## Eliminar

DELETE

```
/persons/{id}
```

---

# Endpoint adicional

Implementar un endpoint que permita registrar simultáneamente una persona y su dirección.

POST

```
/persons/complete
```

---

## DTO esperado

Crear un DTO que contenga dos objetos.

Ejemplo:

```
CreatePersonCompleteInput
```

Su estructura deberá ser equivalente a:

```json
{
  "person": {
    "name": "Juan",
    "email": "juan@email.com",
    "phone": "3000000000"
  },
  "address": {
    "city": "Bogotá",
    "department": "Cundinamarca",
    "street": "Calle 100"
  }
}
```

---

# Comportamiento esperado

El servicio deberá:

1. Crear la persona.
2. Obtener el identificador generado.
3. Asociar la dirección.
4. Guardar la dirección.
5. Retornar la información registrada.

Todo el proceso debe realizarse desde un único endpoint.

---

# Validaciones

Utilizar Bean Validation.

Ejemplos:

- @NotBlank
- @Email
- @NotNull
- @Size

---

# Respuestas HTTP

Utilizar correctamente:

- 200 OK
- 201 Created
- 204 No Content
- 400 Bad Request
- 404 Not Found

---

# Estructura esperada

```
controller

PersonController

service

PersonService

repository

PersonRepository
AddressRepository

entity

Person
Address

dto

PersonDTO
PersonInput

AddressDTO
AddressInput

CreatePersonCompleteInput

mapper

PersonMapper
AddressMapper
```

---

# Entregables

Se debe entregar:

- Proyecto completo
- Base de datos funcionando
- Informe de endpoints en word con imagenes de las pruebas postman
- Capturas del funcionamiento
- Evidencia del endpoint `/persons/complete`

---

# Criterios de evaluación

| Criterio | Valor |
|----------|------:|
| Arquitectura en capas | 20 |
| CRUD | 15 |
| PostgreSQL | 15 |
| DTO | 15 |
| MapStruct | 15 |
| Endpoint adicional | 15 |
| Buenas prácticas | 5 |

Total: 100 puntos

---

# Consideraciones

Se evaluará:

- Organización del proyecto.
- Calidad del código.
- Correcta separación de responsabilidades.
- Uso apropiado de Spring Boot.
- Aplicación de buenas prácticas.
- Funcionamiento del CRUD y del endpoint adicional.