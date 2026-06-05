<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Dashboard crm</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/main.css" />
    <link rel="stylesheet" href="/css/crm.css" />
  </head>
  <body>
    <%@ include file="barraLateral.jsp" %>
    <main>
      <header class="header-inicio">
        <h1 class="welcome-title">Dashboard</h1>
        <p class="subtitle">Resumen comercial de clientes, interesados e interacciones.</p>
      </header>

      <section class="cards-container">
        <article class="card"><p class="card-label">TOTAL DE CLIENTES</p>
            <p class="card-value">${resumen.totalClientes}</p>
        </article>
        <article class="card"><p class="card-label">TOTAL DE INTERESADOS</p>
            <p class="card-value">${resumen.totalInteresados}</p>
        </article>
        <article class="card"><p class="card-label">TOTAL DESCARTADOS</p>
            <p class="card-value">${resumen.totalDescartados}</p>
        </article>
        <article class="card"><p class="card-label">INTERACCIONES DEL DIA</p>
            <p class="card-value">${resumen.interaccionesDelDia}</p>
        </article>
        <article class="card"><p class="card-label">CANAL MAS UTILIZADO</p>
            <p class="card-value">${resumen.canalMasUtilizado}</p>
        </article>
      </section>

      <section class="crm-list">
        <h3>Ultimas interacciones</h3>
        <table class="tbl">
          <thead>
            <tr>
            <th>Persona</th>
            <th>Canal</th>
            <th>Descripcion</th>
            <th>Fecha</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="interaccion" items="${ultimasInteracciones}">
              <tr>
                <td>${interaccion.persona.nombreCompleto}</td>
                <td>${interaccion.canal.nombre}</td>
                <td>${interaccion.descripcion}</td>
                <td>${interaccion.fechaHora}</td>
              </tr>
            </c:forEach>
          </tbody>
        </table>
      </section>
    </main>
  </body>
</html>
