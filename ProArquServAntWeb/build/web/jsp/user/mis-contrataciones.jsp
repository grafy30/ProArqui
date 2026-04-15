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
        <title>Mis Contrataciones</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/user-layout.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/user-dashboard.css">
    </head>
    <body>
        <div class="user-app-layout">
            <jsp:include page="/INCLUDE/sidebar-user.jsp" />

            <div class="user-main-area">
                <jsp:include page="/INCLUDE/header-user.jsp" />

                <main class="user-page-content">
                    <section class="page-section">
                        <div class="container">
                            <div class="card">
                                <h1 style="margin-bottom:20px;">Mis Servicios Contratados</h1>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Personal asignado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Estado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Precio final</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Inicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Fin</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Pago</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (contrataciones != null && !contrataciones.isEmpty()) { %>
                                        <% for (ServicioClienteVistaDTO c : contrataciones) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getIdServicioCliente()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombreServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombrePersonal() != null ? c.getNombrePersonal() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%
                                                    String estadoClase = "status-neutral";
                                                    String estadoTexto = String.valueOf(c.getEstado());

                                                    if ("Contratado".equals(estadoTexto)) {
                                                        estadoClase = "status-pending";
                                                    } else if ("En_Proceso".equals(estadoTexto)) {
                                                        estadoClase = "status-in-progress";
                                                    } else if ("Completado".equals(estadoTexto) || "Finalizado".equals(estadoTexto)) {
                                                        estadoClase = "status-completed";
                                                    } else if ("Cancelado".equals(estadoTexto)) {
                                                        estadoClase = "status-cancelled";
                                                    }
                                                %>
                                                <span class="status-badge <%= estadoClase%>"><%= estadoTexto%></span>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getPrecioFinal() != null ? c.getPrecioFinal() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getFechaInicio() != null ? c.getFechaInicio() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getFechaFin() != null ? c.getFechaFin() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <% if (c.getPrecioFinal() == null) { %>
                                                <span style="color:#888; font-weight:600;">Sin precio definido</span>
                                                <% } else if ("Completado".equals(c.getEstadoPago())) { %>
                                                <span style="color:#16a34a; font-weight:700;">Pagado</span>
                                                <% } else if ("Pendiente".equals(c.getEstadoPago())) { %>
                                                <span style="color:#f59e0b; font-weight:700;">Pago en revisión</span>
                                                <% } else {%>
                                                <a class="btn-primary"
                                                   href="${pageContext.request.contextPath}/user/pago/nuevo?idServicioCliente=<%= c.getIdServicioCliente()%>">
                                                    Pagar
                                                </a>
                                                <% } %>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="8" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                Aún no tienes servicios contratados.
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