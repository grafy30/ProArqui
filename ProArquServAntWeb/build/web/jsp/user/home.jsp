<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Usuario"%>
<%@page import="com.proarqui.entity.Perfil"%>
<%@page import="com.proarqui.entity.Cliente"%>
<%@page import="com.proarqui.enums.RolUsuario"%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
    Perfil perfil = (Perfil) session.getAttribute("perfilLogueado");
    Cliente cliente = (Cliente) session.getAttribute("clienteLogueado");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Panel de Usuario</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    </head>
    <body>

        <jsp:include page="/INCLUDE/header.jsp" />

        <section class="page-section">
            <div class="container">
                <div class="card dashboard-box">
                    <h1>Bienvenido</h1>

                    <% if (perfil != null && perfil.getFotoUrl() != null && !perfil.getFotoUrl().trim().isEmpty()) {%>
                    <div style="margin:20px 0;">
                        <img src="${pageContext.request.contextPath}/<%= perfil.getFotoUrl()%>"
                             alt="Foto perfil"
                             style="width:100px; height:100px; object-fit:cover; border-radius:50%; border:3px solid #ddd;">
                    </div>
                    <% } %>

                    <% if (perfil != null) {%>
                    <p><strong>Nombre:</strong> <%= perfil.getNombres()%></p>
                    <% } %>

                    <% if (usuario != null) {%>
                    <p><strong>Correo:</strong> <%= usuario.getEmail()%></p>
                    <p><strong>Rol:</strong> <%= usuario.getRol()%></p>
                    <% } %>
                </div>

                <% if (usuario != null && usuario.getRol() == RolUsuario.USER) { %>
                <div class="card dashboard-box">
                    <h2>Panel del cliente</h2>
                    <p>Aquí podrás gestionar tus solicitudes, cotizaciones, pagos y perfil.</p>

                    <% if (cliente != null) {%>
                    <p><strong>Teléfono:</strong> <%= cliente.getTelefono() != null ? cliente.getTelefono() : "-"%></p>
                    <p><strong>Dirección:</strong> <%= cliente.getDireccion() != null ? cliente.getDireccion() : "-"%></p>
                    <p><strong>Empresa:</strong> <%= cliente.getEmpresa() != null ? cliente.getEmpresa() : "-"%></p>
                    <p><strong>Tipo de cliente:</strong> <%= cliente.getTipoCliente() != null ? cliente.getTipoCliente() : "-"%></p>
                    <% } %>

                    <div style="margin-top:20px; display:flex; gap:12px; flex-wrap:wrap;">
                        <a class="btn-primary" href="${pageContext.request.contextPath}/user/mis-cotizaciones">Ver mis cotizaciones</a>
                        <a class="btn-secondary" href="${pageContext.request.contextPath}/user/mis-contrataciones">Ver mis contrataciones</a>
                        <a class="btn-secondary" href="${pageContext.request.contextPath}/user/mis-pagos">Ver mis pagos</a>
                    </div>
                    
                </div>
                <% } %>

                <% if (usuario != null && usuario.getRol() == RolUsuario.ADMIN) { %>
                <div class="card dashboard-box">
                    <h2>Panel administrativo</h2>
                    <p>Desde aquí podrás administrar categorías, servicios y cotizaciones.</p>

                    <div class="btn-group" style="justify-content:flex-start; margin-top:20px;">
                        <a class="btn-primary" href="${pageContext.request.contextPath}/admin/dashboard">Ver dashboard</a>
                        <a class="btn-primary" href="${pageContext.request.contextPath}/admin/categorias">Categorías</a>
                        <a class="btn-secondary" href="${pageContext.request.contextPath}/admin/servicios">Servicios</a>
                        <a class="btn-secondary" href="${pageContext.request.contextPath}/admin/cotizaciones">Cotizaciones</a>
                    </div>
                </div>
                <% }%>
            </div>
        </section>

        <jsp:include page="/INCLUDE/footer.jsp" />

    </body>
</html>