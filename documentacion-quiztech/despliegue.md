# Despliegue de QuizTech

## Requisitos
- Ubuntu Server con Java (JDK) y Maven.
- Apache Tomcat para ejecutar la aplicación web.
- Apache HTTP Server como proxy inverso con HTTPS.

## Generación del WAR
Desde la carpeta del proyecto Java se compila y empaqueta la aplicación ejecutando `mvn clean package`, lo que genera el archivo `.war` dentro del directorio `target/`.

## Despliegue en Tomcat
Se copia el archivo `.war` al directorio de aplicaciones de Tomcat (por ejemplo, `/var/lib/tomcat/webapps/`) y se reinicia el servicio con `sudo systemctl restart tomcat`.

## Configuración del proxy inverso en Apache
En el VirtualHost HTTPS (`:443`) se habilita el reenvío de peticiones hacia Tomcat (puerto `8080`) usando `mod_proxy` con las directivas `ProxyPass` y `ProxyPassReverse`. Después se valida con `sudo apache2ctl configtest` y se recarga con `sudo systemctl reload apache2`.

## URL de acceso
La aplicación queda accesible en `https://quiz.ejemplo.prueba/inicio`.