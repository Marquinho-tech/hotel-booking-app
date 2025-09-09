<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Ingresar</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width: 500px">
  <h2 class="mb-3">Iniciar sesión</h2>
  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>
  <form action="${pageContext.request.contextPath}/auth/login" method="post" class="vstack gap-3">
    <input type="email" name="email" placeholder="Email" class="form-control" required />
    <input type="password" name="password" placeholder="Contraseña" class="form-control" required />
    <button class="btn btn-primary">Ingresar</button>
    <p class="text-muted">¿No tienes cuenta? <a href="${pageContext.request.contextPath}/auth/register">Regístrate</a></p>
  </form>
</div>
</body>
</html>
