<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Canales</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header"><h1>Canales</h1></header>
      <form action="/canales" method="post" class="crm-search">
        <input name="nombre" placeholder="Nombre del canal" required />
        <input name="descripcion" placeholder="Descripcion" />
        <button class="btn btn-primary" type="submit">Agregar Canal</button>
      </form>
      <section class="crm-list">
        <table class="tbl">
          <thead><tr><th>Canal</th><th>Descripcion</th></tr></thead>
          <tbody>
            <c:forEach var="canal" items="${canales}">
              <tr><td>${canal.nombre}</td><td>${canal.descripcion}</td></tr>
            </c:forEach>
          </tbody>
        </table>
      </section>
    </main>
  </body>
</html>
