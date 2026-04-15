<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.CategoriaServicio"%>

<%
    List<CategoriaServicio> categorias = (List<CategoriaServicio>) request.getAttribute("categorias");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Administrar Categorías</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin-layout.css">
    </head>
    <body>

        <div class="admin-app-layout">
            <jsp:include page="/INCLUDE/sidebar-admin.jsp" />

            <div class="admin-main-area">
                <jsp:include page="/INCLUDE/header-admin.jsp" />

                <main class="admin-page-content">
                    <section class="page-section">
                        <div class="container">
                            <div class="card">
                                <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:20px;">
                                    <h1>Administrar Categorías</h1>
                                    <a class="btn-primary" href="${pageContext.request.contextPath}/admin/categorias/nuevo">Nueva categoría</a>
                                </div>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Nombre</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Descripción</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Color</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Orden</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Activa</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (categorias != null && !categorias.isEmpty()) { %>
                                        <% for (CategoriaServicio categoria : categorias) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= categoria.getIdCategoria()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= categoria.getNombre()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= categoria.getDescripcion() != null ? categoria.getDescripcion() : "-"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= categoria.getColorHex()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= categoria.getOrdenVisual()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= Boolean.TRUE.equals(categoria.getIsActive()) ? "Sí" : "No"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <a href="${pageContext.request.contextPath}/admin/categorias/editar?id=<%= categoria.getIdCategoria()%>">Editar</a>
                                                |
                                                <a href="${pageContext.request.contextPath}/admin/categorias/eliminar?id=<%= categoria.getIdCategoria()%>"
                                                   onclick="return confirm('¿Seguro que deseas eliminar esta categoría?');">
                                                    Eliminar
                                                </a>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="7" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No hay categorías registradas.
                                            </td>
                                        </tr>
                                        <% }%>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </section>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>             
    </body>
</html>