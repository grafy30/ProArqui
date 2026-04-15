<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.dto.CotizacionVistaDTO"%>

<%
    List<CotizacionVistaDTO> cotizaciones = (List<CotizacionVistaDTO>) request.getAttribute("cotizaciones");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Administrar Cotizaciones</title>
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
                                <h1 style="margin-bottom:20px;">Administrar Cotizaciones</h1>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Cliente</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Proyecto</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Estado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Precio cotizado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Fecha</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (cotizaciones != null && !cotizaciones.isEmpty()) { %>
                                        <% for (CotizacionVistaDTO c : cotizaciones) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getIdCotizacion()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombreCliente()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombreServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getTituloProyecto()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%
                                                    String estadoCotClase = "status-neutral";
                                                    String estadoCotTexto = String.valueOf(c.getEstadoCotizacion());

                                                    if ("Pendiente".equals(estadoCotTexto) || "En_Revision".equals(estadoCotTexto)) {
                                                        estadoCotClase = "status-pending";
                                                    } else if ("Aceptada".equals(estadoCotTexto) || "Cotizada".equals(estadoCotTexto)) {
                                                        estadoCotClase = "status-completed";
                                                    } else if ("Rechazada".equals(estadoCotTexto)) {
                                                        estadoCotClase = "status-cancelled";
                                                    }
                                                %>
                                                <span class="status-badge <%= estadoCotClase%>"><%= estadoCotTexto%></span>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= c.getPrecioCotizado() != null ? c.getPrecioCotizado() : "-"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getFechaSolicitud()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <a href="${pageContext.request.contextPath}/admin/cotizaciones/editar?id=<%= c.getIdCotizacion()%>">
                                                    Responder
                                                </a>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="8" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No hay cotizaciones registradas.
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