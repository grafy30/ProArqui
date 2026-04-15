<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.dto.PagoVistaDTO"%>

<%
    List<PagoVistaDTO> pagos = (List<PagoVistaDTO>) request.getAttribute("pagos");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Mis Pagos</title>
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
                                <h1 style="margin-bottom:20px;">Mis Pagos</h1>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Monto</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Método</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Estado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Referencia</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Fecha</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (pagos != null && !pagos.isEmpty()) { %>
                                        <% for (PagoVistaDTO p : pagos) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getIdPago()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getNombreServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getMonto()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getMetodo()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%
                                                    String estadoPagoClase = "status-neutral";
                                                    String estadoPagoTexto = String.valueOf(p.getEstado());

                                                    if ("Pendiente".equals(estadoPagoTexto)) {
                                                        estadoPagoClase = "status-pending";
                                                    } else if ("Completado".equals(estadoPagoTexto)) {
                                                        estadoPagoClase = "status-completed";
                                                    } else if ("Rechazado".equals(estadoPagoTexto) || "Fallido".equals(estadoPagoTexto)) {
                                                        estadoPagoClase = "status-cancelled";
                                                    }
                                                %>
                                                <span class="status-badge <%= estadoPagoClase%>"><%= estadoPagoTexto%></span>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getComprobanteUrl() != null ? p.getComprobanteUrl() : "-"%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getFechaPago()%></td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="7" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No tienes pagos registrados.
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