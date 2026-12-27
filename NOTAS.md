# 🚀 Estado del Proyecto y Arquitectura (API Informática)

## 1. Servidor de Base de Datos (Docker)
- **Servidor:** Corriendo en un contenedor aislado nativo llamado `mysql-local` (Puerto 3306).
- **Persistencia:** Mapeado al volumen seguro `de_mysql_data` en el disco duro.
- **Base de datos inicializada:** `testdb` con la tabla `productos`.
- **Entorno Gráfico de Docker:** Administrado visualmente desde Portainer en `http://localhost:9000`.

## 2. Comandos Diarios para el Servidor (Por si acaso)
- Arrancar MySQL: `docker start mysql-local` (O usar el botón Play verde en Portainer).
- Estado de los contenedores: `docker ps -a`

## 3. Configuración de Spring Boot
- **Versión de Java:** Java 25 (SDK 25.0.4 detectado por IntelliJ).
- **Formato de propiedades:** Configurado jerárquicamente en `src/main/resources/application.yaml`.
- **Campos de Auditoría Automáticos:** La entidad `ProductEntity.java` tiene inyectadas las etiquetas `@PrePersist` y `@PreUpdate` para calcular las fechas de creación y actualización solas sin enviarlas en el JSON.
- **Arranque del API:** Configurado y guardado dentro de la pestaña **Services** de IntelliJ con el nombre `ApiInformatica`.

## 4. MapStruct
- MapStruct instalado

## 5. Capturar errores con @RestControllerAdvice

- Ver como capturar errores con esta anotacion y despues ver como hacerlo como en mi proyecto
- del trabajo s

## 6. OPEN API COMO LIBRERIA IGUAL QUE EN MI PROYECTO

## 6. Pendiente terminar
- Crear imagen Docker del proyecto

## 7. @RestControllerAdvice
- Ver como crear validaciones personalizadas hay un standard
- El estándar oficial en Spring Framework y Spring Boot para mensajes de error en 
- APIs REST es RFC 9457 (Problem Details), implementado mediante la clase 
- ProblemDetail y la interfaz ErrorResponse
