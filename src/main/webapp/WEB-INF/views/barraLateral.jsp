<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<aside class="sidebar">
  <div class="profile-section">
    <div class="profile-info">
       <img src="${pageContext.request.contextPath}/img/LOGO.png"
            alt="Logo">
      <small>${sessionScope.usuario}</small>
    </div>
  </div>

  <nav class="nav-menu">
    <a href="/dashboard">Dashboard</a>
    <a href="/interacciones">Interacciones</a>
    <a href="/clientes">Clientes</a>
    <a href="/canales">Canales</a>
    <a href="/metricas">Metricas</a>
    <a href="/logout">Cerrar Sesion</a>
  </nav>
</aside>
