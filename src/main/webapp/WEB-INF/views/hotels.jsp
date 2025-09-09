<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Resultados</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-4">
  <a href="${pageContext.request.contextPath}/app/" class="btn btn-link">&larr; Volver</a>
  <h2>Hoteles disponibles</h2>
  <c:if test="${empty hotels}">
    <div class="alert alert-warning">No se encontraron hoteles.</div>
  </c:if>
  <div class="row">
    <c:forEach items="${hotels}" var="h">
      <div class="col-md-4">
        <div class="card mb-3 shadow-sm">
          <div class="card-body">
            <h5 class="card-title">${h.name}</h5>
            <p class="card-text">${h.city} - ${h.address}</p>
            <a href="${pageContext.request.contextPath}/app/rooms?hotelId=${h.id}" class="btn btn-primary btn-sm">Ver habitaciones</a>
          </div>
        </div>
      </div>
    </c:forEach>
  </div>
</div>
</body>
</html>
