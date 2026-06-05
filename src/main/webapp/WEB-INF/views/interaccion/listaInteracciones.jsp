<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Interacciones</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header">
        <div class="header-titulos">
          <h1>Interacciones</h1>
          <p>Interacciones con los interesados, clientes.</p>
        </div>
        <a href="/interacciones/nueva"><button class="btn btn-primary">Nueva Interaccion</button></a>
      </header>

      <nav class="crm-filtros">
        <a class="${estadoActual == 'TODOS' ? 'filtro-activo' : ''}"
            href="/interacciones?estado=TODOS">Todos</a>
        <a class="${estadoActual == 'INTERESADO' ? 'filtro-activo' : ''}"
            href="/interacciones?estado=INTERESADO">Interesados</a>
        <a class="${estadoActual == 'CLIENTE' ? 'filtro-activo' : ''}"
            href="/interacciones?estado=CLIENTE">Clientes</a>
        <a class="${estadoActual == 'DESCARTADO' ? 'filtro-activo' : ''}"
            href="/interacciones?estado=DESCARTADO">Descartados</a>
      </nav>

      <section class="crm-list">
        <form method="get" action="/interacciones"
                 class="crm-form crm-form-search">
          <input type="hidden" name="estado"
                 value="${estadoActual}" />
          <label>Buscar persona:</label>
          <input name="busqueda" value="${busqueda}"
                 placeholder="DNI, Nombre o Apellido" class="input" />
          <button class="btn btn-primary"
                 type="submit">Buscar</button>
          <c:if test="${not empty busqueda}">
            <a href="/interacciones?estado=${estadoActual}"
                 class="btn btn-secondary">Limpiar</a>
          </c:if>
        </form>
        <table class="tbl">
          <thead>
            <tr>
              <th>Persona</th>
              <th>DNI</th>
              <th>Telefono</th>
              <th>Canal inicial</th>
              <th>Primera interaccion</th>
              <th>Estado</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="interaccion" items="${interacciones}">
              <tr>
                <td>${interaccion.persona.nombreCompleto}</td>
                <td>${interaccion.persona.dni}</td>
                <td>${interaccion.persona.celular}</td>
                <td>${interaccion.persona.canalNombre}</td>
                <td>${interaccion.fechaHora}</td>
                <td><span class="badge-estado">${interaccion.persona.estado}</span>
                </td>
                <td class="crm-actions">
                  <c:choose>
                    <c:when test="${interaccion.persona.estado == 'INTERESADO'}">
                      <a href="/interacciones/editar/${interaccion.persona.id}">
                      <button
                         class="btn-icono"
                         type="button">Editar</button></a>
                      <a href="/interacciones/persona/${interaccion.persona.id}/historial">
                      <button
                         class="btn-icono"
                         type="button">Historial</button></a>
                      <a href="/personas/${interaccion.persona.id}/compra">
                      <button
                         class="btn-icono"
                         type="button">Compra</button></a>
                      <form action="/interacciones/persona/${interaccion.persona.id}/descartar"
                         method="post"
                         class="form-inline">
                      <button
                         class="btn-icono btn-danger"
                         type="submit">Descartar</button>
                      </form>
                    </c:when>
                    <c:when test="${interaccion.persona.estado == 'CLIENTE'}">
                      <a href="/interacciones/persona/${interaccion.persona.id}/historial">
                      <button
                         class="btn-icono btn-historial" type="button">Historial</button>
                      </a>
                      <a href="/clientes#persona-${interaccion.persona.id}">
                      <button
                         class="btn-icono"
                         type="button">Direccion</button>
                      </a>
                    </c:when>
                    <c:when test="${interaccion.persona.estado == 'DESCARTADO'}">
                      <a href="/interacciones/persona/${interaccion.persona.id}/historial">
                      <button
                         class="btn-icono"
                         type="button">Historial</button>
                      </a>
                      <form action="/interacciones/persona/${interaccion.persona.id}/rescatar"
                         method="post"
                         class="form-inline">
                      <button
                         class="btn-icono btn-rescatar"
                         type="submit">Rescatar</button>
                      </form>
                    </c:when>
                    <c:otherwise>
                      <a href="/interacciones/persona/${interaccion.persona.id}/historial">
                      <button
                         class="btn-icono"
                         type="button">Historial</button>
                      </a>
                    </c:otherwise>
                  </c:choose>
                </td>
              </tr>
            </c:forEach>
            <c:if test="${empty interacciones}">
              <tr>
              <td colspan="7">No hay registros para el estado seleccionado.</td>
              </tr>
            </c:if>
          </tbody>
        </table>
      </section>
    </main>
  </body>
</html>
