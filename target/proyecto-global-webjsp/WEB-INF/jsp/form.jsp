<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <title>Agregar Persona</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <link href="${pageContext.request.contextPath}/css/estilos.css" rel="stylesheet" />
</head>
<body>
  <header class="topbar">
    <div class="container">
      <h1 class="brand"><a href="${pageContext.request.contextPath}/personas">Universitas</a></h1>
      <nav class="nav">
        <a class="nav__link nav__link--active" href="${pageContext.request.contextPath}/personas">Agregar</a>
        <a class="nav__link" href="${pageContext.request.contextPath}/personas?action=listar">Listado</a>
      </nav>
    </div>
  </header>

  <main class="container">
    <section class="card">
      <h2 class="card__title">Registro de Persona</h2>

      <c:if test="${not empty error}">
        <div class="alert alert--error">${error}</div>
      </c:if>

      <form action="${pageContext.request.contextPath}/personas" method="post" class="form grid">
        <div class="form__group">
          <label for="nombre" class="form__label">Nombre</label>
          <input id="nombre" name="nombre" type="text" class="form__control" required value="${param.nombre}" />
        </div>

        <div class="form__group">
          <label for="apellido" class="form__label">Apellido</label>
          <input id="apellido" name="apellido" type="text" class="form__control" required value="${param.apellido}" />
        </div>

        <div class="form__group grid--full">
          <label for="email" class="form__label">Email</label>
          <input id="email" name="email" type="email" class="form__control" required value="${param.email}" />
        </div>

        <div class="form__actions">
          <button type="submit" class="btn btn--primary">Guardar</button>
          <a href="${pageContext.request.contextPath}/personas?action=listar" class="btn">Ver listado</a>
        </div>
      </form>
    </section>
  </main>
</body>
</html>
