<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Pago"%>
<%@page import="com.proarqui.enums.EstadoPago"%>

<%
    Pago pago = (Pago) request.getAttribute("pago");
    EstadoPago[] estados = (EstadoPago[]) request.getAttribute("estados");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Actualizar Pago</title>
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
                        <div class="auth-card" style="max-width: 700px;">
                            <h1>Actualizar Estado del Pago</h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% } %>

                            <% if (pago != null) {%>
                            <form method="post" action="${pageContext.request.contextPath}/admin/pagos/actualizar">
                                <input type="hidden" name="idPago" value="<%= pago.getIdPago()%>">

                                <div class="form-group">
                                    <label>ID Pago</label>
                                    <input type="text" value="<%= pago.getIdPago()%>" disabled>
                                </div>

                                <div class="form-group">
                                    <label>ID Servicio Cliente</label>
                                    <input type="text" value="<%= pago.getIdServicioCliente()%>" disabled>
                                </div>

                                <div class="form-group">
                                    <label>Monto</label>
                                    <input type="text" value="<%= pago.getMonto()%>" disabled>
                                </div>

                                <div class="form-group">
                                    <label>Estado</label>
                                    <select name="estado" required style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <% if (estados != null) { %>
                                        <% for (EstadoPago estado : estados) {%>
                                        <option value="<%= estado.name()%>"
                                                <%= pago.getEstado() != null && pago.getEstado().equals(estado) ? "selected" : ""%>>
                                            <%= estado.name()%>
                                        </option>
                                        <% } %>
                                        <% }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Observaciones</label>
                                    <input type="text" name="observaciones"
                                           value="<%= pago.getObservaciones() != null ? pago.getObservaciones() : ""%>">
                                </div>

                                <button type="submit" class="btn-primary">Actualizar pago</button>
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