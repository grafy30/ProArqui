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
        <title>Administrar Pagos</title>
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
                                    <h1>Administrar Pagos</h1>
                                    <a class="btn-primary" href="${pageContext.request.contextPath}/admin/pagos/nuevo">Nuevo pago</a>
                                </div>

                                <table style="width:100%; border-collapse: collapse;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:12px; border:1px solid #ddd;">ID</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Cliente</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Monto</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Método</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Estado</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Fecha</th>
                                            <th style="padding:12px; border:1px solid #ddd;">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (pagos != null && !pagos.isEmpty()) { %>
                                        <% for (PagoVistaDTO p : pagos) {%>
                                        <tr>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getIdPago()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getNombreCliente()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getNombreServicio()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getMonto()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getMetodo()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <%
                                                    String estadoPagoClaseAdmin = "status-neutral";
                                                    String estadoPagoTextoAdmin = String.valueOf(p.getEstado());

                                                    if ("Pendiente".equals(estadoPagoTextoAdmin)) {
                                                        estadoPagoClaseAdmin = "status-pending";
                                                    } else if ("Completado".equals(estadoPagoTextoAdmin)) {
                                                        estadoPagoClaseAdmin = "status-completed";
                                                    } else if ("Rechazado".equals(estadoPagoTextoAdmin) || "Fallido".equals(estadoPagoTextoAdmin)) {
                                                        estadoPagoClaseAdmin = "status-cancelled";
                                                    }
                                                %>
                                                <span class="status-badge <%= estadoPagoClaseAdmin%>"><%= estadoPagoTextoAdmin%></span>
                                            </td>
                                            <td style="padding:12px; border:1px solid #ddd;"><%= p.getFechaPago()%></td>
                                            <td style="padding:12px; border:1px solid #ddd;">
                                                <a href="${pageContext.request.contextPath}/admin/pagos/editar?id=<%= p.getIdPago()%>">Actualizar estado</a>
                                            </td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr>
                                            <td colspan="8" style="padding:12px; border:1px solid #ddd; text-align:center;">
                                                No hay pagos registrados.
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