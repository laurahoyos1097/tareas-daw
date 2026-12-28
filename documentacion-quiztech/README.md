# QuizTech

## Descripción de la aplicación
QuizTech es una aplicación web orientada a la realización y gestión de cuestionarios técnicos en entorno educativo, desplegada sobre una arquitectura Java con proxy inverso.

## Tecnologías utilizadas
- Java
- Jakarta EE
- Apache Tomcat
- Apache HTTP Server

## Servicio DNS
Para evitar depender del archivo `hosts` en cada equipo cliente, el servidor utiliza **BIND9** como servicio DNS local. Resuelve el nombre de dominio `quiz.ejemplo.prueba` a la IP del servidor Ubuntu, permitiendo acceder a QuizTech mediante URL.

## Autor
Laura Hoyos Pedroza