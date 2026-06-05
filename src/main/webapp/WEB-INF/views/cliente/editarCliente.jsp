<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>Editar Cliente</title>
    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/crm.css" />
    <link rel="stylesheet" href="/css/editarCliente.css" />
  </head>
  <body>
    <%@ include file="../barraLateral.jsp" %>
    <main>
      <header class="header">
        <div class="header-titulos">
          <h1>Editar Cliente</h1>
          <p>Solo se permite actualizar datos de contacto y direccion.</p>
        </div>
      </header>

      <form action="/clientes/actualizar" method="post"
            class="crm-form editar-cliente-form">
        <c:if test="${not empty error}">
          <p class="mensaje mensaje-error">${error}</p>
        </c:if>

        <input type="hidden" name="idPersona" value="${cliente.id}" />

        <label>Nombre</label>
        <input name="perNombre" value="${cliente.nombre}" readonly />

        <label>Apellido</label>
        <input name="perApellido" value="${cliente.apellido}" readonly />

        <label>DNI</label>
        <input name="perDNI" value="${cliente.dni}" readonly />

        <label>Direccion</label>
        <input name="perDireccion" value="${cliente.direccionEnvio}" required />

        <label>Telefono</label>
        <input name="perTelefono" value="${cliente.celular}" required />

        <label>Correo</label>
        <input name="perEmail" value="${cliente.correo}" type="email" required />

        <div class="form-actions">
          <button class="btn btn-primary"
          type="submit">Guardar Cambios</button>
          <a href="/clientes"><button class="btn-icono"
          type="button">Cancelar</button></a>
        </div>
      </form>
    </main>
  </body>
</html>
