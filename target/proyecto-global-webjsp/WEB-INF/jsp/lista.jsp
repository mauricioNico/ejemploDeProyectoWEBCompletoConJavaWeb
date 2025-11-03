<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="es"><head>
<meta charset="UTF-8"><title>Listado de Personas</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head><body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary"><div class="container">
  <a class="navbar-brand" href="${pageContext.request.contextPath}/personas">Universitas</a>
  <div class="navbar-nav">
    <a class="nav-link" href="${pageContext.request.contextPath}/personas">Agregar</a>
    <a class="nav-link active" href="${pageContext.request.contextPath}/personas?action=listar">Listado</a>
  </div>
</div></nav>

<div class="container mt-5">
  <div class="card shadow-sm">
    <div class="card-header bg-primary text-white"><h4 class="mb-0">Listado de Personas</h4></div>
    <div class="card-body">
      <table class="table table-striped table-hover align-middle">
        <thead class="table-dark"><tr>
          <th>ID</th><th>Nombre</th><th>Apellido</th><th>Email</th><th>Acciones</th>
        </tr></thead>
        <tbody>
          <c:forEach var="p" items="${personas}">
            <tr>
              <td>${p.id}</td>
              <td>${p.nombre}</td>
              <td>${p.apellido}</td>
              <td>${p.email}</td>
              <td>
                <div class="btn-group btn-group-sm">
                  <a href="${pageContext.request.contextPath}/personas?action=editar&id=${p.id}" 
                     class="btn btn-primary">Editar</a>
                  <a href="${pageContext.request.contextPath}/personas?action=eliminar&id=${p.id}" 
                     class="btn btn-danger" 
                     onclick="return confirm('¿Está seguro de eliminar esta persona?');">Eliminar</a>
                </div>
              </td>
            </tr>
          </c:forEach>
          <c:if test="${empty personas}">
            <tr><td colspan="5" class="text-center text-muted">No hay registros</td></tr>
          </c:if>
        </tbody>
      </table>
      <div class="text-end">
        <a href="${pageContext.request.contextPath}/personas" class="btn btn-success">Agregar nueva persona</a>
      </div>
    </div>
  </div>
</div>
</body></html>
