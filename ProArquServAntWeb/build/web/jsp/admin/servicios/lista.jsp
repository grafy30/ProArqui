<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.Servicio"%>

<%
    List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Administrar Servicios</title>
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
                                    <h1>Administrar Servicios</h1>
                                    <a class="btn-primary" href="${pageContext.request.contextPath}/admin/servicios/nuevo">Nuevo servicio</a>
                                </div>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Categoría</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Nombre</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Precio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Duración</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Imagen</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Activo</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (servicios != null && !servicios.isEmpty()) { %>
                                        <% for (Servicio servicio : servicios) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= servicio.getIdServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= servicio.getIdCategoria()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= servicio.getNombre()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= servicio.getPrecioBase()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= servicio.getDuracionEstimadaDias() != null ? servicio.getDuracionEstimadaDias() + " días" : "-"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <% if (servicio.getImagenUrl() != null) {%>
                                                <img src="${pageContext.request.contextPath}/<%= servicio.getImagenUrl()%>"
                                                     alt="img"
                                                     style="width:70px; height:50px; object-fit:cover; border-radius:6px;">
                                                <% } else { %>
                                                -
                                                <% }%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= Boolean.TRUE.equals(servicio.getIsActive()) ? "Sí" : "No"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <a href="${pageContext.request.contextPath}/admin/servicios/editar?id=<%= servicio.getIdServicio()%>">Editar</a>
                                                |
                                                <a href="${pageContext.request.contextPath}/admin/servicios/eliminar?id=<%= servicio.getIdServicio()%>"
                                                   onclick="return confirm('¿Seguro que deseas eliminar este servicio?');">
                                                    Eliminar
                                                </a>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="8" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No hay servicios registrados.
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