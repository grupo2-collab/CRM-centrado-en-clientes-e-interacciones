<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Cerrar Compra</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header">
        <h1>Cerrar Compra</h1>
      </header>

      <form action="/personas/${persona.id}/compra" method="post" class="crm-form">
        <c:if test="${not empty error}">
            <p class="mensaje mensaje-error">${error}
        </p>
        </c:if>
        <label>DNI</label>
        <input name="perDNI" value="${persona.dni}" pattern="[0-9]{8}" maxlength="8" required />
        <label>Telefono</label>
        <input name="perTelefono" value="${persona.celular}" required />
        <label>Email</label>
        <input name="perEmail" value="${persona.correo}" type="email" required />
        <label>Direccion</label>
        <input name="perDireccion" value="${persona.direccionEnvio}" required />
        <div class="btn-group">
          <button
              class="btn btn-primary"
              type="submit">Guardar Compra</button>
          <a href="/interacciones?estado=INTERESADO"
              class="btn btn-secondary">Cancelar</a>
        </div>
      </form>
    </main>
  </body>
</html>
