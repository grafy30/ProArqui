<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String contextPath = request.getContextPath();
    String uri = request.getRequestURI();
%>

<aside class="user-sidebar" id="userSidebar">
    <div class="user-sidebar-head">
        <h2>Mi Panel</h2>
        <p>Gestión de cliente</p>
    </div>

    <nav class="user-sidebar-nav">
        <a class="<%= uri.contains("/user/home") ? "active" : ""%>" href="<%= contextPath%>/user/home">
            <span class="nav-icon">🏠</span>
            <span>Dashboard</span>
        </a>

        <a class="<%= uri.contains("/user/mis-cotizaciones") ? "active" : ""%>" href="<%= contextPath%>/user/mis-cotizaciones">
            <span class="nav-icon">📋</span>
            <span>Mis cotizaciones</span>
        </a>

        <a class="<%= uri.contains("/user/mis-contrataciones") ? "active" : ""%>" href="<%= contextPath%>/user/mis-contrataciones">
            <span class="nav-icon">🛠️</span>
            <span>Mis contrataciones</span>
        </a>

        <a class="<%= uri.contains("/user/mis-pagos") ? "active" : ""%>" href="<%= contextPath%>/user/mis-pagos">
            <span class="nav-icon">💳</span>
            <span>Mis pagos</span>
        </a>

        <a class="<%= uri.contains("/user/perfil") ? "active" : ""%>" href="<%= contextPath%>/user/perfil">
            <span class="nav-icon">👤</span>
            <span>Mi perfil</span>
        </a>

        <a href="<%= contextPath%>/cotizacion/nueva">
            <span class="nav-icon">➕</span>
            <span>Nueva cotización</span>
        </a>
    </nav>
</aside>