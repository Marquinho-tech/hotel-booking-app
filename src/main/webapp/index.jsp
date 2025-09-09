<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Hotel Booking App</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
  <div class="container">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/app/">Hoteles</a>
    <div class="ms-auto">
      <c:choose>
        <c:when test="${not empty sessionScope.user}">
          <span class="text-white me-3">Hola, ${sessionScope.user.name}</span>
          <a href="${pageContext.request.contextPath}/booking/my" class="btn btn-outline-light btn-sm me-2">Mis Reservas</a>
          <a href="${pageContext.request.contextPath}/auth/logout" class="btn btn-danger btn-sm">Salir</a>
        </c:when>
        <c:otherwise>
          <a href="${pageContext.request.contextPath}/auth" class="btn btn-outline-light btn-sm">Ingresar</a>
        </c:otherwise>
      </c:choose>
    </div>
  </div>
</nav>

<div class="container">
  <div class="card p-4 shadow-sm">
    <h1 class="mb-3">Busca tu hotel</h1>
    <form action="${pageContext.request.contextPath}/app/search" method="get" class="row g-3">
      <div class="col-md-6">
        <label class="form-label">Ciudad</label>
        <input type="text" name="city" class="form-control" placeholder="Ej: Santiago" required>
      </div>
      <div class="col-12">
        <button class="btn btn-primary">Buscar</button>
      </div>
    </form>
  </div>
</div>
</body>
</html>
