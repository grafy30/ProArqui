<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Personal"%>

<%
    String modo = (String) request.getAttribute("modo");
    Personal personalItem = (Personal) request.getAttribute("personalItem");
    String error = (String) request.getAttribute("error");

    if (personalItem == null) {
        personalItem = new Personal();
    }

    boolean esEdicion = "editar".equals(modo);
    String actionUrl = esEdicion
            ? request.getContextPath() + "/admin/personal/actualizar"
            : request.getContextPath() + "/admin/personal/guardar";
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title><%= esEdicion ? "Editar Personal" : "Nuevo Personal"%></title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin-layout.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    </head>
    <body>

        <div class="admin-app-layout">
            <jsp:include page="/INCLUDE/sidebar-admin.jsp" />

            <div class="admin-main-area">
                <jsp:include page="/INCLUDE/header-admin.jsp" />

                <main class="admin-page-content">
                    <div class="auth-container">
                        <div class="auth-card" style="max-width: 750px;">
                            <h1><%= esEdicion ? "Editar Personal" : "Nuevo Personal"%></h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% } %>

                            <% if (personalItem.getFotoUrl() != null && !personalItem.getFotoUrl().trim().isEmpty()) {%>
                            <div style="text-align:center; margin-bottom:20px;">
                                <img src="${pageContext.request.contextPath}/<%= personalItem.getFotoUrl()%>"
                                     alt="Foto personal"
                                     style="width:120px; height:120px; object-fit:cover; border-radius:50%; border:3px solid #ddd;">
                            </div>
                            <% }%>

                            <form method="post" action="<%= actionUrl%>" enctype="multipart/form-data">
                                <% if (esEdicion) {%>
                                <input type="hidden" name="idPersonal" value="<%= personalItem.getIdPersonal()%>">
                                <% }%>

                                <div class="form-group">
                                    <label>Nombres</label>
                                    <input type="text" name="nombres" value="<%= personalItem.getNombres() != null ? personalItem.getNombres() : ""%>" required>
                                </div>

                                <div class="form-group">
                                    <label>Cargo</label>
                                    <input type="text" name="cargo" value="<%= personalItem.getCargo() != null ? personalItem.getCargo() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Correo</label>
                                    <input type="email" name="correo" value="<%= personalItem.getCorreo() != null ? personalItem.getCorreo() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Teléfono</label>
                                    <input type="text" name="telefono" value="<%= personalItem.getTelefono() != null ? personalItem.getTelefono() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Foto del personal</label>
                                    <input type="file" name="fotoFile" accept="image/*">
                                </div>

                                <div class="form-group">
                                    <label>Descripción</label>
                                    <input type="text" name="descripcion" value="<%= personalItem.getDescripcion() != null ? personalItem.getDescripcion() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label style="display:flex; align-items:center; gap:10px;">
                                        <input type="checkbox" name="isActive" <%= Boolean.TRUE.equals(personalItem.getIsActive()) ? "checked" : ""%>>
                                        Activo
                                    </label>
                                </div>

                                <button type="submit" class="btn-primary">
                                    <%= esEdicion ? "Actualizar personal" : "Guardar personal"%>
                                </button>
                            </form>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>               
    </body>
</html>