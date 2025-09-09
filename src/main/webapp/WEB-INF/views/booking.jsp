<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Reserva</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-4">
  <a href="${pageContext.request.contextPath}/app/" class="btn btn-link">&larr; Inicio</a>
  <h2>Reservar habitación</h2>
  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>
  <c:if test="${empty sessionScope.user}">
    <div class="alert alert-info">
      Debes iniciar sesión para reservar. <a href="${pageContext.request.contextPath}/auth">Ir a login</a>
    </div>
  </c:if>
  <c:if test="${not empty room}">
    <div class="card mb-3">
      <div class="card-body">
        <h5 class="card-title">${room.hotel.name} - ${room.type}</h5>
        <p>Capacidad: ${room.capacity} | Precio por noche: $${room.pricePerNight}</p>
      </div>
    </div>
  </c:if>
  <form action="${pageContext.request.contextPath}/booking" method="post" class="row g-3">
    <input type="hidden" name="roomId" value="${param.roomId}" />
    <div class="col-md-3">
      <label class="form-label">Entrada</label>
      <input type="date" name="checkIn" class="form-control" required>
    </div>
    <div class="col-md-3">
      <label class="form-label">Salida</label>
      <input type="date" name="checkOut" class="form-control" required>
    </div>
    <div class="col-md-2">
      <label class="form-label">Huéspedes</label>
      <input type="number" name="guests" min="1" value="1" class="form-control" required>
    </div>
    <div class="col-12">
      <button class="btn btn-success">Confirmar</button>
    </div>
  </form>
</div>
</body>
</html>
