<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String contextPath = request.getContextPath();
    String uri = request.getRequestURI();
%>

<aside class="admin-sidebar" id="adminSidebar">
    <div class="admin-sidebar-head">
        <h2>Administración</h2>
        <p>Gestión interna</p>
    </div>

    <nav class="admin-sidebar-nav">
        <a class="<%= uri.contains("/admin/dashboard") ? "active" : ""%>" href="<%= contextPath%>/admin/dashboard">
            <span class="nav-icon">📊</span>
            <span>Dashboard</span>
        </a>

        <a class="<%= uri.contains("/admin/personal") ? "active" : ""%>" href="<%= contextPath%>/admin/personal">
            <span class="nav-icon">👥</span>
            <span>Personal</span>
        </a>

        <a class="<%= uri.contains("/admin/categorias") ? "active" : ""%>" href="<%= contextPath%>/admin/categorias">
            <span class="nav-icon">🗂️</span>
            <span>Categorías</span>
        </a>

        <a class="<%= uri.contains("/admin/servicios") ? "active" : ""%>" href="<%= contextPath%>/admin/servicios">
            <span class="nav-icon">🧱</span>
            <span>Servicios</span>
        </a>

        <a class="<%= uri.contains("/admin/cotizaciones") ? "active" : ""%>" href="<%= contextPath%>/admin/cotizaciones">
            <span class="nav-icon">📝</span>
            <span>Cotizaciones</span>
        </a>

        <a class="<%= uri.contains("/admin/contrataciones") ? "active" : ""%>" href="<%= contextPath%>/admin/contrataciones">
            <span class="nav-icon">📁</span>
            <span>Contrataciones</span>
        </a>

        <a class="<%= uri.contains("/admin/pagos") ? "active" : ""%>" href="<%= contextPath%>/admin/pagos">
            <span class="nav-icon">💰</span>
            <span>Pagos</span>
        </a>
    </nav>
</aside>