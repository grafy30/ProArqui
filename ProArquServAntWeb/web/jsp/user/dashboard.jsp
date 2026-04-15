<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.dto.UserDashboardDTO"%>
<%@page import="com.proarqui.dto.CotizacionVistaDTO"%>
<%@page import="com.proarqui.dto.PagoVistaDTO"%>
<%@page import="com.proarqui.dto.ServicioClienteVistaDTO"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.Date"%>

<%!
    private String estadoClass(String estado) {
        if (estado == null) {
            return "badge-neutral";
        }

        String e = estado.trim().toLowerCase();

        if (e.contains("pendiente")) {
            return "badge-warning";
        }
        if (e.contains("revision")) {
            return "badge-info";
        }
        if (e.contains("cotizada")) {
            return "badge-primary";
        }
        if (e.contains("aceptada")) {
            return "badge-success";
        }
        if (e.contains("rechazada")) {
            return "badge-danger";
        }
        if (e.contains("contratado")) {
            return "badge-primary";
        }
        if (e.contains("proceso")) {
            return "badge-info";
        }
        if (e.contains("completado")) {
            return "badge-success";
        }
        if (e.contains("cancelado")) {
            return "badge-danger";
        }

        return "badge-neutral";
    }

    private String safe(Object value) {
        return value != null ? value.toString() : "-";
    }
%>

<%
    UserDashboardDTO resumen = (UserDashboardDTO) request.getAttribute("resumen");
    if (resumen == null) {
        resumen = new UserDashboardDTO();
    }

    String contextPath = request.getContextPath();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    DecimalFormat money = new DecimalFormat("#,##0.00");
    String fechaActual = sdf.format(new Date());

    String mensajeResumen = "Aquí puedes revisar tus cotizaciones, servicios y pagos más recientes.";

    if (resumen.getPagosPendientes() > 0) {
        mensajeResumen = "Tienes " + resumen.getPagosPendientes() + " pago(s) pendiente(s) por revisar.";
    } else if (resumen.getCotizacionesPendientes() > 0) {
        mensajeResumen = "Tienes " + resumen.getCotizacionesPendientes() + " cotización(es) pendiente(s) de atención.";
    } else if (resumen.getServiciosActivos() > 0) {
        mensajeResumen = "Tienes " + resumen.getServiciosActivos() + " servicio(s) activo(s) en este momento.";
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Dashboard Usuario</title>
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

                    <section class="ud-page">
                        <div class="ud-container">

                            <div class="ud-hero">
                                <div class="ud-hero-left">
                                    <span class="ud-kicker">Panel del cliente</span>
                                    <h1>Bienvenido, <%= resumen.getNombreCliente() != null ? resumen.getNombreCliente() : "Usuario"%></h1>
                                    <p class="ud-subtitle"><%= mensajeResumen%></p>

                                    <div class="ud-meta">
                                        <div class="ud-meta-item">
                                            <span class="ud-meta-label">Tipo de cliente</span>
                                            <strong><%= resumen.getTipoCliente() != null ? resumen.getTipoCliente() : "-"%></strong>
                                        </div>
                                        <div class="ud-meta-item">
                                            <span class="ud-meta-label">Fecha</span>
                                            <strong><%= fechaActual%></strong>
                                        </div>
                                    </div>
                                </div>

                                <div class="ud-hero-right">
                                    <div class="ud-next-step-card">
                                        <span class="ud-next-step-label">Próximo paso</span>
                                        <h3>
                                            <%
                                                if (resumen.getPagosPendientes() > 0) {
                                                    out.print("Revisar pagos pendientes");
                                                } else if (resumen.getCotizacionesPendientes() > 0) {
                                                    out.print("Dar seguimiento a tus cotizaciones");
                                                } else if (resumen.getServiciosActivos() > 0) {
                                                    out.print("Monitorear servicios activos");
                                                } else {
                                                    out.print("Solicitar una nueva cotización");
                                                }
                                            %>
                                        </h3>
                                        <p>
                                            <%
                                                if (resumen.getPagosPendientes() > 0) {
                                                    out.print("Verifica tus pagos pendientes para mantener tus servicios al día.");
                                                } else if (resumen.getCotizacionesPendientes() > 0) {
                                                    out.print("Consulta el estado de tus solicitudes recientes.");
                                                } else if (resumen.getServiciosActivos() > 0) {
                                                    out.print("Revisa el avance de tus servicios contratados.");
                                                } else {
                                                    out.print("Empieza un nuevo proyecto desde tu panel.");
                                                }
                                            %>
                                        </p>
                                    </div>
                                </div>
                            </div>

                            <div class="ud-actions">
                                <a class="ud-btn ud-btn-primary" href="<%= contextPath%>/cotizacion/nueva">Solicitar cotización</a>
                                <a class="ud-btn ud-btn-secondary" href="<%= contextPath%>/user/mis-cotizaciones">Mis cotizaciones</a>
                                <a class="ud-btn ud-btn-secondary" href="<%= contextPath%>/user/mis-contrataciones">Mis contrataciones</a>
                                <a class="ud-btn ud-btn-secondary" href="<%= contextPath%>/user/mis-pagos">Mis pagos</a>
                                <a class="ud-btn ud-btn-secondary" href="<%= contextPath%>/user/perfil">Mi perfil</a>
                            </div>

                            <div class="ud-stats-grid">
                                <div class="ud-stat-card">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">📋</span>
                                        <span class="ud-stat-title">Total cotizaciones</span>
                                    </div>
                                    <div class="ud-stat-value"><%= resumen.getTotalCotizaciones()%></div>
                                    <div class="ud-stat-foot">Solicitudes registradas</div>
                                </div>

                                <div class="ud-stat-card warning">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">⏳</span>
                                        <span class="ud-stat-title">Cotizaciones pendientes</span>
                                    </div>
                                    <div class="ud-stat-value"><%= resumen.getCotizacionesPendientes()%></div>
                                    <div class="ud-stat-foot">Pendientes de respuesta o revisión</div>
                                </div>

                                <div class="ud-stat-card">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">🛠️</span>
                                        <span class="ud-stat-title">Total servicios</span>
                                    </div>
                                    <div class="ud-stat-value"><%= resumen.getTotalServicios()%></div>
                                    <div class="ud-stat-foot">Servicios contratados históricamente</div>
                                </div>

                                <div class="ud-stat-card info">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">🚀</span>
                                        <span class="ud-stat-title">Servicios activos</span>
                                    </div>
                                    <div class="ud-stat-value"><%= resumen.getServiciosActivos()%></div>
                                    <div class="ud-stat-foot">Actualmente en curso</div>
                                </div>

                                <div class="ud-stat-card">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">💳</span>
                                        <span class="ud-stat-title">Total pagos</span>
                                    </div>
                                    <div class="ud-stat-value"><%= resumen.getTotalPagos()%></div>
                                    <div class="ud-stat-foot">Pagos registrados</div>
                                </div>

                                <div class="ud-stat-card danger">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">⚠️</span>
                                        <span class="ud-stat-title">Pagos pendientes</span>
                                    </div>
                                    <div class="ud-stat-value"><%= resumen.getPagosPendientes()%></div>
                                    <div class="ud-stat-foot">Requieren seguimiento</div>
                                </div>

                                <div class="ud-stat-card success ud-stat-card-wide">
                                    <div class="ud-stat-top">
                                        <span class="ud-stat-icon">💰</span>
                                        <span class="ud-stat-title">Total pagado</span>
                                    </div>
                                    <div class="ud-stat-value">S/ <%= money.format(resumen.getTotalPagado())%></div>
                                    <div class="ud-stat-foot">Monto acumulado pagado por tus servicios</div>
                                </div>
                            </div>

                            <div class="ud-content-grid">
                                <div class="ud-panel">
                                    <div class="ud-panel-header">
                                        <div>
                                            <h2>Últimas cotizaciones</h2>
                                            <p>Consulta el estado de tus solicitudes recientes.</p>
                                        </div>
                                    </div>

                                    <div class="ud-table-wrap">
                                        <table class="ud-table">
                                            <thead>
                                                <tr>
                                                    <th>Servicio</th>
                                                    <th>Proyecto</th>
                                                    <th>Ubicación</th>
                                                    <th>Estado</th>
                                                    <th>Precio cotizado</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <% if (resumen.getUltimasCotizaciones() != null && !resumen.getUltimasCotizaciones().isEmpty()) { %>
                                                <% for (CotizacionVistaDTO c : resumen.getUltimasCotizaciones()) {%>
                                                <tr>
                                                    <td><%= safe(c.getNombreServicio())%></td>
                                                    <td><%= safe(c.getTituloProyecto())%></td>
                                                    <td><%= safe(c.getUbicacion())%></td>
                                                    <td>
                                                        <span class="ud-badge <%= estadoClass(c.getEstadoCotizacion() != null ? c.getEstadoCotizacion().toString() : null)%>">
                                                            <%= safe(c.getEstadoCotizacion())%>
                                                        </span>
                                                    </td>
                                                    <td>
                                                        <%= c.getPrecioCotizado() != null ? "S/ " + money.format(c.getPrecioCotizado()) : "-"%>
                                                    </td>
                                                </tr>
                                                <% } %>
                                                <% } else { %>
                                                <tr>
                                                    <td colspan="5">
                                                        <div class="ud-empty-state">
                                                            Aún no tienes cotizaciones registradas.
                                                        </div>
                                                    </td>
                                                </tr>
                                                <% } %>
                                            </tbody>
                                        </table>
                                    </div>
                                </div>

                                <div class="ud-panel">
                                    <div class="ud-panel-header">
                                        <div>
                                            <h2>Últimos pagos</h2>
                                            <p>Resumen de movimientos económicos recientes.</p>
                                        </div>
                                    </div>

                                    <div class="ud-table-wrap">
                                        <table class="ud-table">
                                            <thead>
                                                <tr>
                                                    <th>Servicio</th>
                                                    <th>Monto</th>
                                                    <th>Método</th>
                                                    <th>Estado</th>
                                                    <th>Fecha</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <% if (resumen.getUltimosPagos() != null && !resumen.getUltimosPagos().isEmpty()) { %>
                                                <% for (PagoVistaDTO p : resumen.getUltimosPagos()) {%>
                                                <tr>
                                                    <td><%= safe(p.getNombreServicio())%></td>
                                                    <td><%= p.getMonto() != null ? "S/ " + money.format(p.getMonto()) : "-"%></td>
                                                    <td><%= safe(p.getMetodo())%></td>
                                                    <td>
                                                        <span class="ud-badge <%= estadoClass(p.getEstado() != null ? p.getEstado().toString() : null)%>">
                                                            <%= safe(p.getEstado())%>
                                                        </span>
                                                    </td>
                                                    <td><%= p.getFechaPago() != null ? sdf.format(p.getFechaPago()) : "-"%></td>
                                                </tr>
                                                <% } %>
                                                <% } else { %>
                                                <tr>
                                                    <td colspan="5">
                                                        <div class="ud-empty-state">
                                                            Aún no tienes pagos registrados.
                                                        </div>
                                                    </td>
                                                </tr>
                                                <% } %>
                                            </tbody>
                                        </table>
                                    </div>
                                </div>

                                <div class="ud-panel ud-panel-full">
                                    <div class="ud-panel-header">
                                        <div>
                                            <h2>Últimos servicios</h2>
                                            <p>Visualiza el estado actual de tus contrataciones.</p>
                                        </div>
                                    </div>

                                    <div class="ud-table-wrap">
                                        <table class="ud-table">
                                            <thead>
                                                <tr>
                                                    <th>Servicio</th>
                                                    <th>Personal asignado</th>
                                                    <th>Fecha inicio</th>
                                                    <th>Fecha fin</th>
                                                    <th>Estado</th>
                                                    <th>Precio final</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <% if (resumen.getUltimosServicios() != null && !resumen.getUltimosServicios().isEmpty()) { %>
                                                <% for (ServicioClienteVistaDTO s : resumen.getUltimosServicios()) {%>
                                                <tr>
                                                    <td><%= safe(s.getNombreServicio())%></td>
                                                    <td><%= safe(s.getNombrePersonal())%></td>
                                                    <td><%= s.getFechaInicio() != null ? sdf.format(s.getFechaInicio()) : "-"%></td>
                                                    <td><%= s.getFechaFin() != null ? sdf.format(s.getFechaFin()) : "-"%></td>
                                                    <td>
                                                        <span class="ud-badge <%= estadoClass(s.getEstado() != null ? s.getEstado().toString() : null)%>">
                                                            <%= safe(s.getEstado())%>
                                                        </span>
                                                    </td>
                                                    <td><%= s.getPrecioFinal() != null ? "S/ " + money.format(s.getPrecioFinal()) : "-"%></td>
                                                </tr>
                                                <% } %>
                                                <% } else { %>
                                                <tr>
                                                    <td colspan="6">
                                                        <div class="ud-empty-state">
                                                            Aún no tienes servicios registrados.
                                                        </div>
                                                    </td>
                                                </tr>
                                                <% }%>
                                            </tbody>
                                        </table>
                                    </div>
                                </div>
                            </div>

                        </div>
                    </section>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />                      
            </div>            
        </div>                    
    </body>
</html>