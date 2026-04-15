<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Pago"%>
<%@page import="com.proarqui.enums.MetodoPago"%>

<%
    Pago pago = (Pago) request.getAttribute("pago");
    MetodoPago[] metodos = (MetodoPago[]) request.getAttribute("metodos");
    String error = (String) request.getAttribute("error");

    if (pago == null) {
        pago = new Pago();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Nuevo Pago</title>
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
                            <h1>Registrar Pago</h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% }%>

                            <form method="post" action="${pageContext.request.contextPath}/admin/pagos/guardar">

                                <div class="form-group">
                                    <label>ID Servicio Cliente</label>
                                    <input type="number" name="idServicioCliente"
                                           value="<%= pago.getIdServicioCliente() != null ? pago.getIdServicioCliente() : ""%>" required>
                                </div>

                                <div class="form-group">
                                    <label>Monto</label>
                                    <input type="number" step="0.01" name="monto"
                                           value="<%= pago.getMonto() != null ? pago.getMonto() : ""%>" required>
                                </div>

                                <div class="form-group">
                                    <label>Método</label>
                                    <select name="metodo" required style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <option value="">Seleccione un método</option>
                                        <% if (metodos != null) { %>
                                        <% for (MetodoPago metodo : metodos) {%>
                                        <option value="<%= metodo.name()%>"
                                                <%= pago.getMetodo() != null && pago.getMetodo().equals(metodo) ? "selected" : ""%>>
                                            <%= metodo.name()%>
                                        </option>
                                        <% } %>
                                        <% }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Comprobante / referencia</label>
                                    <input type="text" name="comprobanteUrl"
                                           value="<%= pago.getComprobanteUrl() != null ? pago.getComprobanteUrl() : ""%>"
                                           placeholder="Código, enlace o referencia">
                                </div>

                                <div class="form-group">
                                    <label>Observaciones</label>
                                    <input type="text" name="observaciones"
                                           value="<%= pago.getObservaciones() != null ? pago.getObservaciones() : ""%>">
                                </div>

                                <button type="submit" class="btn-primary">Guardar pago</button>
                            </form>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>
    </body>
</html>