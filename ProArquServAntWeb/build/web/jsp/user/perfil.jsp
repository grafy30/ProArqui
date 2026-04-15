<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Perfil"%>
<%@page import="com.proarqui.entity.Cliente"%>

<%
    Perfil perfil = (Perfil) request.getAttribute("perfil");
    Cliente cliente = (Cliente) request.getAttribute("cliente");
    String error = (String) request.getAttribute("error");

    if (perfil == null) {
        perfil = new Perfil();
    }

    if (cliente == null) {
        cliente = new Cliente();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Mi Perfil</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/user-layout.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/user-dashboard.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    </head>
    <body>

        <div class="user-app-layout">
            <jsp:include page="/INCLUDE/sidebar-user.jsp" />

            <div class="user-main-area">
                <jsp:include page="/INCLUDE/header-user.jsp" />

                <main class="user-page-content">
                    <div class="auth-container">
                        <div class="auth-card" style="max-width: 750px;">
                            <h1>Mi Perfil</h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% } %>

                            <% if (perfil.getFotoUrl() != null && !perfil.getFotoUrl().trim().isEmpty()) {%>
                            <div style="text-align:center; margin-bottom:20px;">
                                <img src="${pageContext.request.contextPath}/<%= perfil.getFotoUrl()%>"
                                     alt="Foto perfil"
                                     style="width:120px; height:120px; object-fit:cover; border-radius:50%; border:3px solid #ddd;">
                            </div>
                            <% }%>

                            <form method="post" 
                                  action="${pageContext.request.contextPath}/user/perfil"
                                  enctype="multipart/form-data">
                                <div class="form-group">
                                    <label>Nombres</label>
                                    <input type="text" name="nombres" value="<%= perfil.getNombres() != null ? perfil.getNombres() : ""%>" required>
                                </div>

                                <div class="form-group">
                                    <label>Nickname</label>
                                    <input type="text" name="nickname" value="<%= perfil.getNickname() != null ? perfil.getNickname() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Foto de perfil</label>
                                    <input type="file" name="fotoFile" accept="image/*">
                                </div>

                                <div class="form-group">
                                    <label>Teléfono</label>
                                    <input type="text" name="telefono" value="<%= cliente.getTelefono() != null ? cliente.getTelefono() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Dirección</label>
                                    <input type="text" name="direccion" value="<%= cliente.getDireccion() != null ? cliente.getDireccion() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Empresa</label>
                                    <input type="text" name="empresa" value="<%= cliente.getEmpresa() != null ? cliente.getEmpresa() : ""%>">
                                </div>

                                <button type="submit" class="btn-primary">Guardar cambios</button>
                            </form>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>                
    </body>
</html>