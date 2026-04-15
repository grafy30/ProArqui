<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.CotizacionServicio"%>
<%@page import="com.proarqui.enums.EstadoCotizacion"%>

<%
    CotizacionServicio cotizacion = (CotizacionServicio) request.getAttribute("cotizacion");
    EstadoCotizacion[] estados = (EstadoCotizacion[]) request.getAttribute("estados");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Responder Cotización</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/admin-layout.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    </head>
    <body>

        <div class="admin-app-layout">
            <jsp:include page="/INCLUDE/sidebar-admin.jsp" />

            <div class="admin-main-area">
                <jsp:include page="/INCLUDE/header-admin.jsp" />

                <main class="admin-page-content">
                    <div class="auth-container">
                        <div class="auth-card" style="max-width: 750px;">
                            <h1>Responder Cotización</h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% } %>

                            <% if (cotizacion != null) {%>
                            <form method="post" action="${pageContext.request.contextPath}/admin/cotizaciones/actualizar">
                                <input type="hidden" name="idCotizacion" value="<%= cotizacion.getIdCotizacion()%>">

                                <div class="form-group">
                                    <label>Proyecto</label>
                                    <input type="text" value="<%= cotizacion.getTituloProyecto()%>" disabled>
                                </div>

                                <div class="form-group">
                                    <label>Ubicación</label>
                                    <input type="text" value="<%= cotizacion.getUbicacion()%>" disabled>
                                </div>

                                <div class="form-group">
                                    <label>Descripción</label>
                                    <input type="text" value="<%= cotizacion.getDescripcionProyecto()%>" disabled>
                                </div>

                                <div class="form-group">
                                    <label>Estado</label>
                                    <select name="estadoCotizacion" required style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <% if (estados != null) { %>
                                        <% for (EstadoCotizacion estado : estados) {%>
                                        <option value="<%= estado.name()%>"
                                                <%= cotizacion.getEstadoCotizacion() != null && cotizacion.getEstadoCotizacion().equals(estado) ? "selected" : ""%>>
                                            <%= estado.name()%>
                                        </option>
                                        <% } %>
                                        <% }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Precio cotizado</label>
                                    <input type="number" step="0.01" name="precioCotizado"
                                           value="<%= cotizacion.getPrecioCotizado() != null ? cotizacion.getPrecioCotizado() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Observaciones del admin</label>
                                    <input type="text" name="observacionesAdmin"
                                           value="<%= cotizacion.getObservacionesAdmin() != null ? cotizacion.getObservacionesAdmin() : ""%>">
                                </div>

                                <button type="submit" class="btn-primary">Guardar respuesta</button>
                            </form>
                            <% }%>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>
    </body>
</html>