<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.CategoriaServicio"%>

<%
    String modo = (String) request.getAttribute("modo");
    CategoriaServicio categoria = (CategoriaServicio) request.getAttribute("categoria");

    if (categoria == null) {
        categoria = new CategoriaServicio();
    }

    boolean esEdicion = "editar".equals(modo);
    String actionUrl = esEdicion
            ? request.getContextPath() + "/admin/categorias/actualizar"
            : request.getContextPath() + "/admin/categorias/guardar";

    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title><%= esEdicion ? "Editar Categoría" : "Nueva Categoría"%></title>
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
            <div class="auth-card" style="max-width: 650px;">
                <h1><%= esEdicion ? "Editar Categoría" : "Nueva Categoría"%></h1>

                <% if (error != null) {%>
                <div class="alert-error"><%= error%></div>
                <% }%>

                <form method="post" action="<%= actionUrl%>">

                    <% if (esEdicion) {%>
                    <input type="hidden" name="idCategoria" value="<%= categoria.getIdCategoria()%>">
                    <% }%>

                    <div class="form-group">
                        <label>Nombre</label>
                        <input type="text" name="nombre"
                               value="<%= categoria.getNombre() != null ? categoria.getNombre() : ""%>" required>
                    </div>

                    <div class="form-group">
                        <label>Descripción</label>
                        <input type="text" name="descripcion"
                               value="<%= categoria.getDescripcion() != null ? categoria.getDescripcion() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Imagen URL</label>
                        <input type="text" name="imagenUrl"
                               value="<%= categoria.getImagenUrl() != null ? categoria.getImagenUrl() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Color HEX</label>
                        <input type="text" name="colorHex"
                               value="<%= categoria.getColorHex() != null ? categoria.getColorHex() : "#3498db"%>">
                    </div>

                    <div class="form-group">
                        <label>Orden visual</label>
                        <input type="number" name="ordenVisual"
                               value="<%= categoria.getOrdenVisual() != null ? categoria.getOrdenVisual() : 0%>">
                    </div>

                    <div class="form-group">
                        <label style="display:flex; align-items:center; gap:10px;">
                            <input type="checkbox" name="isActive"
                                   <%= Boolean.TRUE.equals(categoria.getIsActive()) ? "checked" : ""%>>
                            Activa
                        </label>
                    </div>

                    <button type="submit" class="btn-primary">
                        <%= esEdicion ? "Actualizar categoría" : "Guardar categoría"%>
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