<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Mis Reservas</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-4">
  <a href="${pageContext.request.contextPath}/app/" class="btn btn-link">&larr; Inicio</a>
  <h2>Mis Reservas</h2>
  <c:if test="${empty bookings}">
    <div class="alert alert-info">Aún no tienes reservas.</div>
  </c:if>
  <table class="table table-striped">
    <thead>
    <tr>
      <th>Hotel</th><th>Habitación</th><th>Entrada</th><th>Salida</th><th>Huéspedes</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${bookings}" var="b">
      <tr>
        <td>${b.room.hotel.name}</td>
        <td>${b.room.type}</td>
        <td>${b.checkIn}</td>
        <td>${b.checkOut}</td>
        <td>${b.guests}</td>
      </tr>
    </c:forEach>
    </tbody>
  </table>
</div>
</body>
</html>
