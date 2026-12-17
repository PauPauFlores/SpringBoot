## Instalaciones 👾 

- **Instalación de java (17 o superior, 21 recomendable)** ☕
- **Instalación de spring boot** 🍃

## Para spring Spring Boot 

Spring [Pagina oficial de springboot](https://start.spring.io/)

1. Nos vamos a **Spring Tools**
2. Podemos instalar **Visual studio code** 
3. Se puede instalar en IntelliJ pero no tiene soporte para community, se tiene que descargar aparte , no desde el IDE 
Para ello nos vamos a la parte de **Spring Initializr** ahí se puede crear el proyecto e importarlo, empaquetado en jar, ya usa un Tomcat , usamos una version de java +17, se pueden agregar las dependencias , generar el proyecto 

## En Visual Studio Code 👽🐸

<img src="./imagenes/visual.png" alt="Logo de Spring Boot" width="400">

Se puede descargar desde la pagina oficial de springboot o se puede agregar la extensión desde visual studio code 

## ¿Qué es Spring Boot ? 🤖

- Es rápido, seguro kpara app contectada a cualquier tipo de motor 
- Crea aplicaciones con Spring Framework , RESTful, MVC, IoC, Data Access 
- Incluye un servidor embebido Tomcat 10 
- Versiones de dependencia son auto-administradas 
- Auto configuración de clases proveídas por defecto 

*Todas las verisones son administradas por springboot las autogestiona y autoconfigura por defecto,se agregan al pom*

- Herramientas de desarrollo devtools
- Agrega caracteristicas de monitoreo y metricas para producción, auditing, health 
- Listo para producción, llegar y ejecutar, jar ejecutables (no requiere war) incluye maven no hay que instalarlo, tambien incluye tomcat 
- Spring Data Jpa, Mongo, Seguridad, Testing JUnit, Microservicios, Cloud, Reactivo 

## Sobre el MVC 

<img src="./imagenes/MVC.png" alt="Logo de Spring Boot" width="400">

El controlador hace las peticiones del usuario y muestra la vista, obtiene los datos del modelo el cual accede a la base de datos.

## Sobre el DTO 

Significa **Objeto de transferencia de datos** *Data Transfer Object* 

Un DTO es un objeto que transporta datos entre procesos. La motivación de su uso tiene relación con el hecho que la comunicación entre procesos (Apis) se realiza generalmente mediante interfaces remotas (por ejemplo servicios web), donde cada llamada es una operación costosa. Como la mayor parte del costo de cada llamada está relacionada con la comunicación ida y vuelta entre el cliente y servidor, una forma de reducir el número de llamadas es usando un objeto (el DTO) que agrega los datos que habrían sido transferidos por cada llamada, pero que son integrados en una sola llamada

La diferencia entre un objeto de transferencia de datos y un *objeto de negocio o un objeto de acceso a datos (*data access object , DAO*) es que un DTO no tiene mas comportamiento que almacenar y entregar sus propios datos (metodos mutadores y accesores).

Los DTO son objetos simples que no deben contiener lógica de negocio que requiera pruebas generales.

También sirve para formatear datos , hacerles un proceso adicional que no se podría hacer en el json , formatear una fecha o trabajar con constraseñas etc un proceso adiconal que necesita código.