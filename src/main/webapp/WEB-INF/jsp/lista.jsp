<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Listado de Personas</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <link href="${pageContext.request.contextPath}/css/estilos.css" rel="stylesheet" />
</head>
<body>
  <header class="topbar">
    <div class="container">
      <h1 class="brand"><a href="${pageContext.request.contextPath}/personas">Universitas</a></h1>
      <nav class="nav">
        <a class="nav__link" href="${pageContext.request.contextPath}/personas">Agregar</a>
        <a class="nav__link nav__link--active" href="${pageContext.request.contextPath}/personas?action=listar">Listado</a>
      </nav>
    </div>
  </header>

  <main class="container">
    <section class="card">
      <h2 class="card__title">Listado de Personas</h2>

      <div class="tablewrap">
        <table class="table">
          <thead>
            <tr>
              <th>ID</th><th>Nombre</th><th>Apellido</th><th>Email</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="p" items="${personas}">
              <tr>
                <td>${p.id}</td>
                <td>${p.nombre}</td>
                <td>${p.apellido}</td>
                <td>${p.email}</td>
              </tr>
            </c:forEach>
            <c:if test="${empty personas}">
              <tr>
                <td colspan="4" class="empty">No hay registros</td>
              </tr>
            </c:if>
          </tbody>
        </table>
      </div>

      <div class="actions--end">
        <a href="${pageContext.request.contextPath}/personas" class="btn btn--primary">Agregar nueva persona</a>
      </div>
    </section>
  </main>
</body>
</html>
