<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>crm - Login</title>

    <link rel="stylesheet" href="/css/global.css" />
    <link rel="stylesheet" href="/css/login.css?v=2" />
  </head>
  <body>
    <main class="login-wrapper">

      <form class="login-card" action="/login" method="post">

        <header class="header">
          <div class="logo-container">
          <img src="${pageContext.request.contextPath}/img/LOGO.png"
               alt="Logo de la Empresa">
          </div>
          <h1>Iniciar Sesión</h1>
        </header>

        <c:if test="${not empty error}">
          <p class="mensaje mensaje-error">${error}</p>
        </c:if>

        <div class="form-group">
          <label for="correo">Correo Electrónico</label>
          <div class="input-contenedor">
            <input id="correo" name="correo" type="text"
                   placeholder="Ingrese su correo electrónico" required />
          </div>
        </div>

        <div class="form-group">
          <label for="password">Contraseña</label>
          <div class="input-contenedor">
            <input id="password" name="password" type="password"
                   placeholder="Ingrese su contraseña" required />
          </div>
        </div>

        <button type="submit" class="btn-submit">Iniciar Sesión</button>

      </form>

      <footer class="footer">
        <p class="restricted-text">Acceso restringido a personal autorizado.</p>
      </footer>

    </main>
  </body>
</html>