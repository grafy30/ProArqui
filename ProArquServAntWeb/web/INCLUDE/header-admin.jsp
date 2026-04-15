<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Usuario"%>
<%@page import="com.proarqui.entity.Perfil"%>

<%
    Usuario usuarioHeader = (Usuario) session.getAttribute("usuarioLogueado");
    Perfil perfilHeader = (Perfil) session.getAttribute("perfilLogueado");
    String contextPath = request.getContextPath();
%>

<header class="admin-topbar">
    <div class="admin-topbar-left">
        <button class="admin-sidebar-toggle" type="button" onclick="toggleAdminSidebar()">☰</button>
        <div>
            <div class="admin-topbar-brand">ProArqui Admin</div>
            <div class="admin-topbar-subtitle">Panel administrativo</div>
        </div>
    </div>

    <div class="admin-topbar-right">
        <a class="admin-topbar-link" href="<%= contextPath%>/index.jsp">Ver sitio</a>

        <div class="admin-profile-chip">
            <%
                if (perfilHeader != null && perfilHeader.getFotoUrl() != null && !perfilHeader.getFotoUrl().trim().isEmpty()) {
            %>
            <img src="<%= contextPath%>/<%= perfilHeader.getFotoUrl()%>" alt="Perfil">
            <%
            } else {
            %>
            <div class="admin-profile-avatar-fallback">
                <%= (perfilHeader != null && perfilHeader.getNombres() != null && !perfilHeader.getNombres().isEmpty())
                        ? perfilHeader.getNombres().substring(0, 1).toUpperCase()
                        : "A"%>
            </div>
            <%
                }
            %>

            <div class="admin-profile-info">
                <strong><%= perfilHeader != null && perfilHeader.getNombres() != null ? perfilHeader.getNombres() : "Administrador"%></strong>
                <span><%= usuarioHeader != null ? usuarioHeader.getEmail() : ""%></span>
            </div>
        </div>

        <a class="admin-logout-btn" href="<%= contextPath%>/logout">Cerrar sesión</a>
    </div>
</header>

<script>
    function toggleAdminSidebar() {
        var sidebar = document.getElementById("adminSidebar");
        if (sidebar) {
            sidebar.classList.toggle("open");
        }
    }
</script>