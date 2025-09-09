<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Habitaciones - ${hotel.name}</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-4">
  <a href="${pageContext.request.contextPath}/app/search?city=${hotel.city}" class="btn btn-link">&larr; Volver</a>
  <h2>${hotel.name} - ${hotel.city}</h2>
  <div class="row">
    <c:forEach items="${rooms}" var="r">
      <div class="col-md-4">
        <div class="card mb-3 shadow-sm">
          <div class="card-body">
            <h5 class="card-title">${r.type}</h5>
            <p class="card-text">Capacidad: ${r.capacity}</p>
            <p class="card-text">Precio por noche: $${r.pricePerNight}</p>
            <a class="btn btn-success btn-sm" href="${pageContext.request.contextPath}/booking?roomId=${r.id}">Reservar</a>
          </div>
        </div>
      </div>
    </c:forEach>
  </div>
</div>
</body>
</html>
