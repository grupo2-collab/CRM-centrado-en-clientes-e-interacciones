<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Clientes</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
    <link rel="stylesheet" href="/css/clientes.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header">
        <div class="header-titulos">
          <h1>Clientes</h1>
          <p>Personas cuyo estado actual es CLIENTE.</p>
        </div>
      </header>

      <section class="clientes-list">
        <form method="get" action="/clientes" class="crm-form crm-form-search">
          <label>Buscar cliente:</label>
          <input name="busqueda" value="${busqueda}"
          placeholder="DNI, Nombre o Apellido" class="input" />
          <button class="btn btn-primary" type="submit">Buscar</button>
          <c:if test="${not empty busqueda}">
            <a href="/clientes" class="btn btn-secondary">Limpiar</a>
          </c:if>
        </form>
        <table class="tbl">
          <thead>
            <tr>
              <th>DNI</th>
              <th>Nombre</th>
              <th>Apellido</th>
              <th>Telefono</th>
              <th>Correo</th>
              <th>Direccion</th>
              <th>Canal inicial</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="cliente" items="${clientes}">
              <tr id="persona-${cliente.id}">
                <td>${cliente.dni}</td>
                <td>${cliente.nombre}</td>
                <td>${cliente.apellido}</td>
                <td>${cliente.celular}</td>
                <td>${cliente.correo}</td>
                <td>${cliente.direccionEnvio}</td>
                <td>${cliente.canalNombre}</td>
                <td>
                  <a href="/interacciones/persona/${cliente.id}/historial"><button class="btn-icono"
                            type="button">Historial</button></a>
                  <a href="/clientes/editar/${cliente.id}"><button class="btn-icono"
                            type="button">Editar</button></a>
                  <form action="/clientes/descartar/${cliente.id}" method="post"
                            class="form-inline">
                    <button class="btn-icono btn-danger"
                            type="submit">Descartar</button>
                  </form>
                </td>
              </tr>
            </c:forEach>
            <c:if test="${empty clientes}">
              <tr><td colspan="8">No hay clientes registrados.</td></tr>
            </c:if>
          </tbody>
        </table>
      </section>
    </main>
  </body>
</html>
