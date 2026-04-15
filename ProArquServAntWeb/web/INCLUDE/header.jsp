<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Usuario"%>
<%@page import="com.proarqui.entity.Perfil"%>
<%@page import="com.proarqui.enums.RolUsuario"%>

<%
    Usuario usuarioHeader = (Usuario) session.getAttribute("usuarioLogueado");
    Perfil perfilHeader = (Perfil) session.getAttribute("perfilLogueado");
    String contextPath = request.getContextPath();
%>

<header class="site-header">
    <div class="container header-container">
        <div class="logo">
            <a href="<%= contextPath%>/index.jsp">ProArqui</a>
        </div>

        <nav class="main-nav">
            <a href="<%= contextPath%>/index.jsp">Inicio</a>
            <a href="<%= contextPath%>/servicios">Servicios</a>

            <% if (usuarioHeader == null) {%>
            <a href="<%= contextPath%>/login">Login</a>
            <a href="<%= contextPath%>/register">Registrarse</a>
            <% } else { %> 
            <% if (usuarioHeader.getRol() == RolUsuario.USER) {%>
            <a href="<%= contextPath%>/user/home">Mi panel</a>
            <a href="<%= contextPath%>/user/perfil">Mi perfil</a>
            <a href="<%= contextPath%>/user/mis-cotizaciones">Mis cotizaciones</a>
            <a href="<%= contextPath%>/user/mis-contrataciones">Mis contrataciones</a>
            <a href="<%= contextPath%>/user/mis-pagos">Mis pagos</a>
            <% } %>

            <% if (usuarioHeader.getRol() == RolUsuario.ADMIN) {%>
            <a href="<%= contextPath%>/admin/dashboard">Panel admin</a>
            <a href="<%= contextPath%>/admin/personal">Admin personal</a>
            <a href="<%= contextPath%>/admin/categorias">Admin categorías</a>
            <a href="<%= contextPath%>/admin/servicios">Admin servicios</a>
            <a href="<%= contextPath%>/admin/cotizaciones">Admin cotizaciones</a>
            <a href="<%= contextPath%>/admin/contrataciones">Admin contrataciones</a>
            <a href="<%= contextPath%>/admin/pagos">Admin pagos</a>
            <% } %>

            <% if (perfilHeader != null && perfilHeader.getFotoUrl() != null && !perfilHeader.getFotoUrl().trim().isEmpty()) {%>
            <a href="<%= usuarioHeader.getRol() == RolUsuario.ADMIN
                    ? contextPath + "/admin/dashboard"
                    : contextPath + "/user/perfil"%>"
               style="display:flex; align-items:center; gap:8px;">
                <img src="<%= contextPath%>/<%= perfilHeader.getFotoUrl()%>"
                     alt="Foto perfil"
                     style="width:38px; height:38px; object-fit:cover; border-radius:50%; border:2px solid #ddd;">
                <span><%= perfilHeader.getNombres() != null ? perfilHeader.getNombres() : "Perfil"%></span>
            </a>
            <% }%>

            <a href="<%= contextPath%>/logout">Cerrar sesión</a>
            <% }%>
        </nav>
    </div>
</header>