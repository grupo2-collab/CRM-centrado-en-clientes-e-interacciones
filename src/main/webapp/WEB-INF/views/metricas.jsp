<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Metricas CRM</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/metricas.css" />
  </head>
  <body>
    <%@ include file="barraLateral.jsp" %>
    <main>
      <header class="header-metricas">
        <div class="titulos">
          <small>ANALISIS CRM</small>
          <h1>Metricas</h1>
        </div>
      </header>

      <section class="cuadricula-metricas">
        <article class="tarjeta">
          <h2>Interacciones por canal</h2>
          <div class="metric-list">
            <c:forEach var="item" items="${porCanal}">
              <div class="metric-row">
                <div class="metric-label">
                  <span>
                        ${item.etiqueta}
                  </span>
                  <strong>
                        ${item.valor} (${item.porcentaje}%)
                  </strong>
                </div>
                <div class="bar-container">
                  <div class="bar-fill canal-fill"
                       style="width: ${item.porcentaje}%;"></div>
                </div>
              </div>
            </c:forEach>
            <c:if test="${empty porCanal}">
              <p>No hay interacciones registradas.</p>
            </c:if>
          </div>
        </article>
        <article class="tarjeta">
          <h2>Clientes por estado</h2>
          <div class="metric-list">
            <c:forEach var="item" items="${porEstado}">
              <div class="metric-row">
                <div class="metric-label">
                  <span>
                        ${item.etiqueta}
                  </span>
                  <strong>
                        ${item.valor} (${item.porcentaje}%)
                  </strong>
                </div>
                <div class="bar-container">
                  <div class="bar-fill estado-fill"
                       style="width: ${item.porcentaje}%;"></div>
                </div>
              </div>
            </c:forEach>
          </div>
        </article>
      </section>
    </main>
  </body>
</html>
