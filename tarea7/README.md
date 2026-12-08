# Tarea 7: Instalación de Tomcat y Despliegue de QuizTech (Jakarta EE)

Ejercicio práctico de Despliegue de Aplicaciones Web (DAW) para instalar y configurar Apache Tomcat 10 en Ubuntu Server, preparar permisos de despliegue mediante SFTP, desarrollar una aplicación web con Servlets en Java 17 / Jakarta EE 10 y generar y desplegar un archivo WAR utilizando Maven y FileZilla.

## 🚀 Resultado Visual
![Resultado en Navegador](capturas/captura7.png)

## 🛠️ Tecnologías utilizadas
- Java 17 & Jakarta EE 10 (Servlet API 6.0)
- Apache Maven
- Apache Tomcat 10.1
- Ubuntu Server (UFW, SSH/SFTP)
- NetBeans IDE
- FileZilla
- Visual Studio Code

## 📋 ¿Qué se hizo? (Funcionalidades)
- Instalación y configuración de OpenJDK 17 y Apache Tomcat 10 en Ubuntu Server, habilitando el puerto `8080/tcp` mediante UFW.
- Creación del grupo `tomcat-deploy` y configuración de permisos `2775` en `/var/lib/tomcat10/webapps` para permitir la transferencia directa de archivos WAR mediante SFTP.
- Creación del proyecto web Maven `QuizTech`, configurado con empaquetado `war`, Java 17 y la dependencia `jakarta.servlet-api` (`6.0.0`) con ámbito `provided`.
- Implementación de `BienvenidaServlet` en la ruta `/inicio`, mostrando un mensaje de bienvenida a la aplicación.
- Implementación de `QuizServlet` en la ruta `/quiz`, con un formulario interactivo para responder una pregunta sobre DNS y comprobar si la respuesta es correcta o incorrecta mediante peticiones `GET` y `POST`.
- Generación del archivo `QuizTech.war` mediante Maven y transferencia directa al directorio `/var/lib/tomcat10/webapps` utilizando FileZilla (SFTP).
- Verificación del despliegue automático de la aplicación en Tomcat y comprobación de ambos Servlets desde el navegador de Windows.

## ⚙️ Cómo ejecutarlo localmente
1. Abre el proyecto `QuizTech` en NetBeans.
2. Ejecuta **Clean and Build** para compilar el proyecto y generar el archivo WAR.
3. Comprueba que la compilación finaliza con el mensaje `BUILD SUCCESS`.
4. Localiza el archivo WAR en la carpeta `target` y renómbralo a `QuizTech.war`.
5. Transfiere el archivo mediante FileZilla (SFTP) al directorio `/var/lib/tomcat10/webapps` del servidor Ubuntu.
6. Accede desde el navegador utilizando las siguientes rutas:

   - `http://IP_SERVIDOR:8080/QuizTech/inicio`
   - `http://IP_SERVIDOR:8080/QuizTech/quiz`

   Sustituye `IP_SERVIDOR` por la dirección IP de tu servidor Ubuntu.