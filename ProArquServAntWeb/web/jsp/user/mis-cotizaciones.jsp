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
        <title>Mis Cotizaciones</title>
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
                                <h1 style="margin-bottom:20px;">Mis Cotizaciones</h1>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Proyecto</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Ubicación</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Estado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Precio cotizado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Observaciones</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Fecha</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (cotizaciones != null && !cotizaciones.isEmpty()) { %>
                                        <% for (CotizacionVistaDTO c : cotizaciones) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getIdCotizacion()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getNombreServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getTituloProyecto()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getUbicacion()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getEstadoCotizacion()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= c.getPrecioCotizado() != null ? c.getPrecioCotizado() : "-"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%= c.getObservacionesAdmin() != null ? c.getObservacionesAdmin() : "-"%>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= c.getFechaSolicitud()%></td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="8" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                Aún no tienes cotizaciones registradas.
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