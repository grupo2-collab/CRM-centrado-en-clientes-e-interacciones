<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Historial de Interacciones</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="crm-history-header">
        <h1>Historial de ${persona.nombreCompleto}</h1>
        <p>DNI ${persona.dni} - Estado ${persona.estado}</p>
      </header>

      <section>
        <form action="/interacciones/persona/${persona.id}/historial" method="post" class="crm-form">
          <c:if test="${not empty error}">
          <p
          class="mensaje mensaje-error">${error}
          </p>
          </c:if>
          <label>Canal</label>
          <select name="canalId" required>
            <c:forEach var="canal" items="${canales}">
              <option value="${canal.id}">${canal.nombre}</option>
            </c:forEach>
          </select>
          <label>Descripcion detallada</label>
          <textarea name="descripcion" class="textarea-descripcion" required></textarea>
          <button class="btn btn-primary" type="submit">Guardar Interaccion</button>
        </form>
      </section>

      <section class="table-section">
        <div class="table-header">
          <h2>Lista cronologica</h2>
        </div>
        <table class="tbl">
          <thead>
            <tr>
            <th>Fecha</th>
            <th>Canal</th>
            <th>Contacto</th>
            <th>Descripcion</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="item" items="${historial}">
              <tr>
                <td>${item.fechaHora}</td>
                <td>${item.canal.nombre}</td>
                <td>${item.contactoCanal}</td>
                <td>${item.descripcion}</td>
              </tr>
            </c:forEach>
            <c:if test="${empty historial}">
              <tr>
              <td colspan="4">Aun no hay interacciones para esta persona.
              </td>
              </tr>
            </c:if>
          </tbody>
        </table>
      </section>
    </main>
  </body>
</html>
