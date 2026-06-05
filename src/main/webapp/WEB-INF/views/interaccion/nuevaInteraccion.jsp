<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Nueva Interaccion</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header">
        <h1>Nueva Interaccion</h1>
      </header>
      <form action="/interacciones/nueva" method="post" class="crm-form">
        <c:if test="${not empty error}">
        <p
        class="mensaje mensaje-error">${error}
        </p>
        </c:if>
        <label>Nombre</label>
        <input name="perNombre" required />
        <label>Apellido</label>
        <input name="perApellido" required />
        <label>DNI</label>
        <input name="perDNI" pattern="[0-9]{8}" maxlength="8" required />
        <label>Canal de origen</label>
        <select name="perCanalInicial_FK" required>
          <c:forEach var="canal" items="${canales}">
            <option value="${canal.id}">${canal.nombre}</option>
          </c:forEach>
        </select>
        <label>Telefono</label>
        <input name="perTelefono" required />
        <div class="btn-group">
          <button class="btn btn-primary" type="submit">Guardar Interaccion</button>
          <a href="/interacciones?estado=INTERESADO" class="btn btn-secondary">Cancelar</a>
        </div>
      </form>
    </main>
  </body>
</html>
