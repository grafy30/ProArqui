<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Usuario"%>
<%@page import="com.proarqui.entity.Perfil"%>

<%
    Usuario usuarioHeader = (Usuario) session.getAttribute("usuarioLogueado");
    Perfil perfilHeader = (Perfil) session.getAttribute("perfilLogueado");
    String contextPath = request.getContextPath();
%>

<header class="user-topbar">
    <div class="user-topbar-left">
        <button class="user-sidebar-toggle" type="button" onclick="toggleUserSidebar()">☰</button>
        <div>
            <div class="user-topbar-brand">ProArqui</div>
            <div class="user-topbar-subtitle">Panel de cliente</div>
        </div>
    </div>

    <div class="user-topbar-right">
        <a class="user-topbar-link" href="<%= contextPath%>/index.jsp">Ver sitio</a>

        <a class="user-profile-chip" href="<%= contextPath%>/user/perfil">
            <%
                if (perfilHeader != null && perfilHeader.getFotoUrl() != null && !perfilHeader.getFotoUrl().trim().isEmpty()) {
            %>
            <img src="<%= contextPath%>/<%= perfilHeader.getFotoUrl()%>" alt="Perfil">
            <%
            } else {
            %>
            <div class="user-profile-avatar-fallback">
                <%= (perfilHeader != null && perfilHeader.getNombres() != null && !perfilHeader.getNombres().isEmpty())
                        ? perfilHeader.getNombres().substring(0, 1).toUpperCase()
                        : "U"%>
            </div>
            <%
                }
            %>

            <div class="user-profile-info">
                <strong><%= perfilHeader != null && perfilHeader.getNombres() != null ? perfilHeader.getNombres() : "Usuario"%></strong>
                <span><%= usuarioHeader != null ? usuarioHeader.getEmail() : ""%></span>
            </div>
        </a>

        <a class="user-logout-btn" href="<%= contextPath%>/logout">Cerrar sesión</a>
    </div>
</header>

<script>
    function toggleUserSidebar() {
        var sidebar = document.getElementById("userSidebar");
        if (sidebar) {
            sidebar.classList.toggle("open");
        }
    }
</script>