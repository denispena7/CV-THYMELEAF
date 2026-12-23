# CV Altair

Aplicación web para la creación y gestión de currículums profesionales, desarrollada con Spring Boot y Thymeleaf. Permite a los usuarios gestionar su información personal, experiencia laboral, formación académica y aptitudes desde un editor centralizado, con una vista previa del documento antes de su descarga.

## Funcionalidades

- **Autenticación:** acceso mediante inicio de sesión con Spring Security.
- **Datos personales:** gestión de información de contacto y perfil del usuario.
- **Experiencia laboral:** registro y gestión de experiencias profesionales.
- **Formación académica:** incorporación y gestión de estudios y titulaciones.
- **Aptitudes:** gestión de habilidades y competencias.
- **Vista previa:** visualización del currículum con los datos registrados.
- **Generación de PDF:** conversión del currículum a un documento PDF descargable (en desarrollo).

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java | Lenguaje principal |
| Spring Boot | Framework de desarrollo backend |
| Spring MVC | Arquitectura y gestión de peticiones HTTP |
| Spring Security | Autenticación y control de acceso |
| Thymeleaf | Motor de plantillas para las vistas |
| MySQL | Sistema de gestión de bases de datos |
| Hibernate / JPA | Persistencia y mapeo objeto-relacional |
| HTML5 | Estructura de las páginas |
| CSS3 | Diseño y estilos |
| JavaScript | Interactividad en el cliente |
| Maven | Gestión de dependencias y construcción |

## Arquitectura

El proyecto sigue el patrón **Modelo-Vista-Controlador (MVC)**, separando las responsabilidades de cada capa:

- **Model:** entidades JPA y objetos de transferencia de datos (DTO).
- **View:** plantillas Thymeleaf y recursos estáticos HTML, CSS y JavaScript.
- **Controller:** recibe las peticiones HTTP, coordina las operaciones y devuelve las vistas correspondientes.
- **Service:** concentra la lógica de negocio y las operaciones relacionadas con los datos.
- **Repository:** proporciona el acceso a la base de datos mediante Spring Data JPA.

La aplicación utiliza servicios independientes para gestionar las distintas entidades del currículum, favoreciendo la separación de responsabilidades y el mantenimiento del código.

## Estructura del proyecto

```text
src/
├── main/
│   ├── java/
│   │   └── edu/altair/
│   │       └── cv_altair/
│   │           ├── controller/
│   │           ├── service/
│   │           ├── repository/
│   │           ├── entity/
│   │           ├── dto/
│   │           ├── mapper/
│   │           └── config/
│   │
│   └── resources/
│       ├── static/
│       │   ├── css/
│       │   ├── js/
│       │   └── img/
│       │
│       ├── templates/
│       │   ├── cv/
│       │   └── fragments/
│       │
│       └── application.properties
│
└── test/
```


## Estado del proyecto

La autenticación, el alta de los apartados del currículum y la visualización previa forman parte de la implementación actual. La presentación del PDF es mejorable y gestiones de modificación y baja de elementos ha quedado pendiente.