<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.Servicio"%>
<%@page import="com.proarqui.entity.CategoriaServicio"%>

<%
    String modo = (String) request.getAttribute("modo");
    Servicio servicio = (Servicio) request.getAttribute("servicio");
    List<CategoriaServicio> categorias = (List<CategoriaServicio>) request.getAttribute("categorias");

    if (servicio == null) {
        servicio = new Servicio();
    }

    boolean esEdicion = "editar".equals(modo);
    String actionUrl = esEdicion
            ? request.getContextPath() + "/admin/servicios/actualizar"
            : request.getContextPath() + "/admin/servicios/guardar";

    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title><%= esEdicion ? "Editar Servicio" : "Nuevo Servicio"%></title>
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
                        <div class="auth-card" style="max-width: 700px;">
                            <h1><%= esEdicion ? "Editar Servicio" : "Nuevo Servicio"%></h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% }%>

                            <form method="post" action="<%= actionUrl%>">

                                <% if (esEdicion) {%>
                                <input type="hidden" name="idServicio" value="<%= servicio.getIdServicio()%>">
                                <% } %>

                                <div class="form-group">
                                    <label>Categoría</label>
                                    <select name="idCategoria" required style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <option value="">Seleccione una categoría</option>
                                        <% if (categorias != null) { %>
                                        <% for (CategoriaServicio categoria : categorias) {%>
                                        <option value="<%= categoria.getIdCategoria()%>"
                                                <%= servicio.getIdCategoria() != null && servicio.getIdCategoria().equals(categoria.getIdCategoria()) ? "selected" : ""%>>
                                            <%= categoria.getNombre()%>
                                        </option>
                                        <% } %>
                                        <% }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Nombre</label>
                                    <input type="text" name="nombre" value="<%= servicio.getNombre() != null ? servicio.getNombre() : ""%>" required>
                                </div>

                                <div class="form-group">
                                    <label>Descripción</label>
                                    <input type="text" name="descripcion" value="<%= servicio.getDescripcion() != null ? servicio.getDescripcion() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Precio base</label>
                                    <input type="number" step="0.01" name="precioBase" value="<%= servicio.getPrecioBase() != null ? servicio.getPrecioBase() : ""%>" required>
                                </div>

                                <div class="form-group">
                                    <label>Duración estimada (días)</label>
                                    <input type="number" name="duracionEstimadaDias" value="<%= servicio.getDuracionEstimadaDias() != null ? servicio.getDuracionEstimadaDias() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Imagen URL</label>
                                    <input type="text" name="imagenUrl" value="<%= servicio.getImagenUrl() != null ? servicio.getImagenUrl() : ""%>"
                                           placeholder="assets/img/services/diseno-conceptual.png">
                                </div>

                                <div class="form-group">
                                    <label style="display:flex; align-items:center; gap:10px;">
                                        <input type="checkbox" name="isActive" <%= Boolean.TRUE.equals(servicio.getIsActive()) ? "checked" : ""%>>
                                        Activo
                                    </label>
                                </div>

                                <% if (servicio.getImagenUrl() != null && !servicio.getImagenUrl().trim().isEmpty()) {%>
                                <div class="form-group">
                                    <label>Vista previa</label>
                                    <img src="${pageContext.request.contextPath}/<%= servicio.getImagenUrl()%>"
                                         alt="preview"
                                         style="width:180px; height:120px; object-fit:cover; border-radius:8px;">
                                </div>
                                <% }%>

                                <button type="submit" class="btn-primary">
                                    <%= esEdicion ? "Actualizar servicio" : "Guardar servicio"%>
                                </button>
                            </form>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>              

    </body>
</html>