<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Editar Prospecto</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
    <link rel="stylesheet" href="/css/editarInteraccion.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header">
        <div class="header-titulos">
          <h1>Editar Prospecto</h1>
          <p>Correccion de datos de identidad registrados desde interacciones.</p>
        </div>
      </header>

      <form action="/interacciones/actualizar" method="post"
          class="crm-form editar-interaccion-form">
        <c:if test="${not empty error}">
          <p class="mensaje mensaje-error">${error}</p>
        </c:if>

        <input type="hidden" name="idPersona" value="${persona.id}" />

        <label>Nombre</label>
        <input name="perNombre"
               value="${empty perNombre ? persona.nombre : perNombre}" required />

        <label>Apellido</label>
        <input name="perApellido"
               value="${empty perApellido ? persona.apellido : perApellido}" required />

        <label>DNI</label>
        <input name="perDNI" value="${empty perDNI ? persona.dni : perDNI}"
        pattern="[0-9]{8}" maxlength="8" required />

        <div class="readonly-summary">
          <p><strong>Estado:</strong> ${persona.estado}</p>
          <p><strong>Telefono:</strong> ${persona.celular}</p>
          <p><strong>Canal inicial:</strong> ${persona.canalNombre}</p>
        </div>

        <div class="form-actions">
          <button class="btn btn-primary" type="submit">Guardar Cambios</button>
          <a href="/interacciones?estado=TODOS"><button class="btn-icono"
                    type="button">Cancelar</button></a>
        </div>
      </form>
    </main>
  </body>
</html>
