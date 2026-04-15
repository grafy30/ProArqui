<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.dto.AdminDashboardDTO"%>

<%
    AdminDashboardDTO resumen = (AdminDashboardDTO) request.getAttribute("resumen");

    if (resumen == null) {
        resumen = new AdminDashboardDTO();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Dashboard Admin</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin-layout.css">
        <style>
            .dashboard-title {
                margin-bottom: 24px;
            }

            .stats-grid {
                display: grid;
                grid-template-columns: repeat(4, 1fr);
                gap: 20px;
            }

            .stat-card {
                background: #ffffff;
                border-radius: 18px;
                padding: 24px;
                box-shadow: 0 10px 24px rgba(0,0,0,0.06);
            }

            .stat-card h3 {
                font-size: 14px;
                color: #666;
                margin-bottom: 10px;
            }

            .stat-card .value {
                font-size: 30px;
                font-weight: 700;
                color: #111;
            }

            .section-card {
                background: #ffffff;
                border-radius: 18px;
                padding: 24px;
                box-shadow: 0 10px 24px rgba(0,0,0,0.06);
                margin-top: 28px;
            }

            .quick-links {
                display: flex;
                gap: 12px;
                flex-wrap: wrap;
                margin-top: 16px;
            }

            @media (max-width: 1000px) {
                .stats-grid {
                    grid-template-columns: repeat(2, 1fr);
                }
            }

            @media (max-width: 600px) {
                .stats-grid {
                    grid-template-columns: 1fr;
                }
            }
        </style>
    </head>
    <body>

        <div class="admin-app-layout">
            <jsp:include page="/INCLUDE/sidebar-admin.jsp" />

            <div class="admin-main-area">
                <jsp:include page="/INCLUDE/header-admin.jsp" />

                <main class="admin-page-content">
                    <section class="page-section">
                        <div class="container">
                            <div class="dashboard-title">
                                <h1>Dashboard Administrativo</h1>
                                <p>Resumen general de la operación del sistema.</p>
                            </div>

                            <div class="stats-grid">
                                <div class="stat-card">
                                    <h3>Total cotizaciones</h3>
                                    <div class="value"><%= resumen.getTotalCotizaciones()%></div>
                                </div>

                                <div class="stat-card">
                                    <h3>Cotizaciones pendientes</h3>
                                    <div class="value"><%= resumen.getCotizacionesPendientes()%></div>
                                </div>

                                <div class="stat-card">
                                    <h3>Total contrataciones</h3>
                                    <div class="value"><%= resumen.getTotalContrataciones()%></div>
                                </div>

                                <div class="stat-card">
                                    <h3>Contrataciones activas</h3>
                                    <div class="value"><%= resumen.getContratacionesActivas()%></div>
                                </div>

                                <div class="stat-card">
                                    <h3>Total pagos</h3>
                                    <div class="value"><%= resumen.getTotalPagos()%></div>
                                </div>

                                <div class="stat-card">
                                    <h3>Pagos completados</h3>
                                    <div class="value"><%= resumen.getPagosCompletados()%></div>
                                </div>

                                <div class="stat-card" style="grid-column: span 2;">
                                    <h3>Ingresos totales cobrados</h3>
                                    <div class="value">$<%= resumen.getIngresosTotales()%></div>
                                </div>
                            </div>

                            <div class="section-card">
                                <h2>Accesos rápidos</h2>
                                <div class="quick-links">
                                    <a class="btn-primary" href="${pageContext.request.contextPath}/admin/cotizaciones">Cotizaciones</a>
                                    <a class="btn-secondary" href="${pageContext.request.contextPath}/admin/contrataciones">Contrataciones</a>
                                    <a class="btn-secondary" href="${pageContext.request.contextPath}/admin/servicios">Servicios</a>
                                    <a class="btn-secondary" href="${pageContext.request.contextPath}/admin/personal">Personal</a>
                                    <a class="btn-secondary" href="${pageContext.request.contextPath}/admin/pagos">Pagos</a>
                                </div>
                            </div>

                            <div class="section-card">
                                <h2>Últimas cotizaciones</h2>
                                <table style="width:100%; border-collapse: collapse; margin-top:16px;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:10px; border:1px solid #ddd;">Cliente</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Proyecto</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Estado</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (resumen.getUltimasCotizaciones() != null && !resumen.getUltimasCotizaciones().isEmpty()) { %>
                                        <% for (com.proarqui.dto.CotizacionVistaDTO c : resumen.getUltimasCotizaciones()) {%>
                                        <tr>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= c.getNombreCliente()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= c.getNombreServicio()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= c.getTituloProyecto()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= c.getEstadoCotizacion()%></td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr><td colspan="4" style="padding:10px; border:1px solid #ddd; text-align:center;">Sin registros</td></tr>
                                        <% } %>
                                    </tbody>
                                </table>
                            </div>

                            <div class="section-card">
                                <h2>Últimos pagos</h2>
                                <table style="width:100%; border-collapse: collapse; margin-top:16px;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:10px; border:1px solid #ddd;">Cliente</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Monto</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Estado</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (resumen.getUltimosPagos() != null && !resumen.getUltimosPagos().isEmpty()) { %>
                                        <% for (com.proarqui.dto.PagoVistaDTO p : resumen.getUltimosPagos()) {%>
                                        <tr>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= p.getNombreCliente()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= p.getNombreServicio()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;">$<%= p.getMonto()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= p.getEstado()%></td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr><td colspan="4" style="padding:10px; border:1px solid #ddd; text-align:center;">Sin registros</td></tr>
                                        <% } %>
                                    </tbody>
                                </table>
                            </div>

                            <div class="section-card">
                                <h2>Últimas contrataciones</h2>
                                <table style="width:100%; border-collapse: collapse; margin-top:16px;">
                                    <thead>
                                        <tr style="background:#f1f5f9;">
                                            <th style="padding:10px; border:1px solid #ddd;">Cliente</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Servicio</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Personal</th>
                                            <th style="padding:10px; border:1px solid #ddd;">Estado</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% if (resumen.getUltimasContrataciones() != null && !resumen.getUltimasContrataciones().isEmpty()) { %>
                                        <% for (com.proarqui.dto.ServicioClienteVistaDTO s : resumen.getUltimasContrataciones()) {%>
                                        <tr>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= s.getNombreCliente()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= s.getNombreServicio()%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= s.getNombrePersonal() != null ? s.getNombrePersonal() : "-"%></td>
                                            <td style="padding:10px; border:1px solid #ddd;"><%= s.getEstado()%></td>
                                        </tr>
                                        <% } %>
                                        <% } else { %>
                                        <tr><td colspan="4" style="padding:10px; border:1px solid #ddd; text-align:center;">Sin registros</td></tr>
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