<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <title>${not empty persona ? 'Editar' : 'Agregar'} Persona</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <!-- Bootstrap -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">

  <!-- Navbar -->
  <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
      <a class="navbar-brand" href="${pageContext.request.contextPath}/personas">Universitas</a>
      <div class="navbar-nav">
        <a class="nav-link active" href="${pageContext.request.contextPath}/personas">Agregar</a>
        <a class="nav-link" href="${pageContext.request.contextPath}/personas?action=listar">Listado</a>
      </div>
    </div>
  </nav>

  <!-- Contenido -->
  <div class="container mt-5">
    <div class="card shadow-sm">
      <div class="card-header bg-primary text-white">
        <h4 class="mb-0">Registro de Persona</h4>
      </div>

      <div class="card-body">
        <!-- Alerta de error (si viene seteada por el Servlet) -->
        <c:if test="${not empty error}">
          <div class="alert alert-danger" role="alert">
            ${error}
          </div>
        </c:if>

        <!-- Formulario -->
        <form action="${pageContext.request.contextPath}/personas" method="post" class="row g-3">
          <c:if test="${not empty persona}">
            <input type="hidden" name="id" value="${persona.id}" />
          </c:if>
          <div class="col-md-6">
            <label for="nombre" class="form-label">Nombre</label>
            <input id="nombre" name="nombre" type="text" class="form-control" required 
                   value="${not empty persona ? persona.nombre : param.nombre}" />
          </div>

          <div class="col-md-6">
            <label for="apellido" class="form-label">Apellido</label>
            <input id="apellido" name="apellido" type="text" class="form-control" required 
                   value="${not empty persona ? persona.apellido : param.apellido}" />
          </div>

          <div class="col-12">
            <label for="email" class="form-label">Email</label>
            <input id="email" name="email" type="email" class="form-control" required 
                   value="${not empty persona ? persona.email : param.email}" />
          </div>

          <div class="col-12 text-end">
            <button type="submit" class="btn btn-success">${not empty persona ? 'Actualizar' : 'Guardar'}</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/personas?action=listar">Ver listado</a>
          </div>
        </form>
      </div>
    </div>
  </div>

  <!-- Bootstrap JS (opcional) -->
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

