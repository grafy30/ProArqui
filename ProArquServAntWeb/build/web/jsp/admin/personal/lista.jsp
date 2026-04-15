<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.Personal"%>

<%
    List<Personal> personal = (List<Personal>) request.getAttribute("personal");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Administrar Personal</title>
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
                                    <h1>Administrar Personal</h1>
                                    <a class="btn-primary" href="${pageContext.request.contextPath}/admin/personal/nuevo">Nuevo personal</a>
                                </div>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Foto</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Nombre</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Cargo</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Correo</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Teléfono</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Activo</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (personal != null && !personal.isEmpty()) { %>
                                        <% for (Personal p : personal) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getIdPersonal()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <% if (p.getFotoUrl() != null && !p.getFotoUrl().trim().isEmpty()) {%>
                                                <img src="${pageContext.request.contextPath}/<%= p.getFotoUrl()%>"
                                                     alt="foto"
                                                     style="width:50px; height:50px; object-fit:cover; border-radius:50%;">
                                                <% } else { %>
                                                -
                                                <% }%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getNombres()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getCargo() != null ? p.getCargo() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getCorreo() != null ? p.getCorreo() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getTelefono() != null ? p.getTelefono() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= Boolean.TRUE.equals(p.getIsActive()) ? "Sí" : "No"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <a href="${pageContext.request.contextPath}/admin/personal/editar?id=<%= p.getIdPersonal()%>">Editar</a>
                                                |
                                                <a href="${pageContext.request.contextPath}/admin/personal/eliminar?id=<%= p.getIdPersonal()%>"
                                                   onclick="return confirm('¿Seguro que deseas eliminar este registro?');">Eliminar</a>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="8" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No hay personal registrado.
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