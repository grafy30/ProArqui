<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.dto.ServicioClienteVistaDTO"%>

<%
    List<ServicioClienteVistaDTO> contrataciones = (List<ServicioClienteVistaDTO>) request.getAttribute("contrataciones");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Contrataciones</title>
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
                                    <h1>Servicios Contratados</h1>
                                    <a class="btn-primary" href="${pageContext.request.contextPath}/admin/contrataciones/nuevo">Nueva contratación</a>
                                </div>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Cliente</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Personal</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Estado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Precio final</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Inicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Fin</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (contrataciones != null && !contrataciones.isEmpty()) { %>
                                        <% for (ServicioClienteVistaDTO c : contrataciones) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getIdServicioCliente()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombreCliente()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombreServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombrePersonal() != null ? c.getNombrePersonal() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getEstado()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getPrecioFinal() != null ? c.getPrecioFinal() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getFechaInicio() != null ? c.getFechaInicio() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getFechaFin() != null ? c.getFechaFin() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <a href="${pageContext.request.contextPath}/admin/contrataciones/editar?id=<%= c.getIdServicioCliente()%>">Editar</a>
                                                |
                                                <a href="${pageContext.request.contextPath}/admin/contrataciones/eliminar?id=<%= c.getIdServicioCliente()%>"
                                                   onclick="return confirm('¿Seguro que deseas eliminar esta contratación?');">Eliminar</a>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="9" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No hay contrataciones registradas.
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