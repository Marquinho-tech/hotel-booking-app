# Hotel Booking App (Servlets + JSP + JPA)

Proyecto de ejemplo para una app de reservas de hoteles usando **Java EE 8** (Servlets/JSP/JPA), **Hibernate**, **MySQL** y **Maven**.

## Requisitos
- JDK 8+
- Maven 3+
- Tomcat 9 (u otro contenedor compatible con Servlets 4.0/JSP 2.3)
- MySQL 8

## Configuración de Base de Datos
Crea una base de datos llamada `hotel_app` y ajusta credenciales en `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/hotel_app?useSSL=false&amp;serverTimezone=UTC"/>
<property name="javax.persistence.jdbc.user" value="root"/>
<property name="javax.persistence.jdbc.password" value="root"/>
```

`hibernate.hbm2ddl.auto=update` generará/actualizará tablas automáticamente en desarrollo.

## Compilar y desplegar
```bash
mvn clean package
```
Copia `target/hotel-booking-app.war` a `TOMCAT_HOME/webapps/` y arranca Tomcat.

- Inicio: `http://localhost:8080/hotel-booking-app/`
- Buscar hoteles: `/app/search?city=Santiago`
- Ver habitaciones: `/app/rooms?hotelId={id}`
- Login/Registro: `/auth`, `/auth/register`
- Reservar: `/booking?roomId={id}`
- Mis reservas: `/booking/my`

## Seguridad
- Hashing de contraseñas con **BCrypt** (`org.mindrot:jbcrypt`).
- Validación en servidor con Bean Validation (Hibernate Validator).
- Consultas con JPA para evitar inyección SQL.

## Estructura
- Entidades: `User`, `Hotel`, `Room`, `Booking`
- DAOs: `UserDAO`, `HotelDAO`, `RoomDAO`, `BookingDAO`
- Servlets: `FrontController`, `AuthServlet`, `BookingServlet`
- Vistas JSP en `src/main/webapp/WEB-INF/views/`

## Datos de ejemplo
Puedes insertar datos manualmente (ejecuta SQL o crea un pequeño main/servlet de seed) para cargar hoteles y habitaciones.

## Notas
Este es un esqueleto mínimo para la actividad. Amplía:
- Disponibilidad por fecha (evitar solapamientos).
- Cancelación de reservas.
- Paginación/orden en búsquedas.
- Filtros por precio/capacidad.
- Pruebas con H2 y un perfil Maven de test.
```

