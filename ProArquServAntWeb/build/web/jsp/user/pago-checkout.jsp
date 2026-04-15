<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.ServicioCliente"%>
<%@page import="com.proarqui.entity.Pago"%>
<%@page import="com.proarqui.enums.MetodoPago"%>

<%
    ServicioCliente servicioCliente = (ServicioCliente) request.getAttribute("servicioCliente");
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
        <title>Pago Seguro</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/user-layout.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/user-dashboard.css">
        <style>
            .checkout-wrapper {
                max-width: 980px;
                margin: 40px auto;
                display: grid;
                grid-template-columns: 1.2fr 0.8fr;
                gap: 30px;
                padding: 0 20px;
            }
            .checkout-card, .summary-card {
                background: #fff;
                border-radius: 18px;
                box-shadow: 0 10px 30px rgba(0,0,0,0.08);
                padding: 30px;
            }
            .checkout-card h1 {
                margin-bottom: 8px;
            }
            .checkout-subtitle {
                color: #666;
                margin-bottom: 24px;
            }
            .payment-badges {
                display: flex;
                gap: 10px;
                margin-bottom: 20px;
                flex-wrap: wrap;
            }
            .payment-badge {
                padding: 8px 12px;
                background: #f3f6fb;
                border-radius: 999px;
                font-size: 13px;
                font-weight: 600;
            }
            .form-group {
                margin-bottom: 16px;
            }
            .form-group label {
                display: block;
                margin-bottom: 7px;
                font-weight: 600;
            }
            .form-group input, .form-group select {
                width: 100%;
                padding: 13px 14px;
                border: 1px solid #d7dce5;
                border-radius: 12px;
                font-size: 15px;
            }
            .checkout-btn {
                width: 100%;
                padding: 14px;
                border: none;
                border-radius: 12px;
                background: #1f4fd1;
                color: #fff;
                font-size: 16px;
                font-weight: 700;
                cursor: pointer;
            }
            .summary-card h3 {
                margin-bottom: 18px;
            }
            .summary-row {
                display: flex;
                justify-content: space-between;
                margin-bottom: 12px;
            }
            .summary-total {
                margin-top: 18px;
                padding-top: 16px;
                border-top: 1px solid #e6eaf1;
                font-size: 20px;
                font-weight: 700;
                display: flex;
                justify-content: space-between;
            }
            .alert-error {
                background: #ffe5e5;
                color: #b00020;
                padding: 10px;
                border-radius: 8px;
                margin-bottom: 15px;
            }
        </style>
    </head>
    <body>

        <div class="user-app-layout">
            <jsp:include page="/INCLUDE/sidebar-user.jsp" />

            <div class="user-main-area">
                <jsp:include page="/INCLUDE/header-user.jsp" />

                <main class="user-page-content">
                    <div class="checkout-wrapper">
                        <div class="checkout-card">
                            <h1>Pago seguro</h1>
                            <p class="checkout-subtitle">Completa tu pago para continuar con tu servicio contratado.</p>

                            <div class="payment-badges">
                                <span class="payment-badge">Tarjeta</span>
                                <span class="payment-badge">Transferencia</span>
                                <span class="payment-badge">Efectivo</span>
                                <span class="payment-badge">Procesamiento seguro</span>
                            </div>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% }%>

                            <form method="post" action="${pageContext.request.contextPath}/user/pago/nuevo">
                                <input type="hidden" name="idServicioCliente" value="<%= servicioCliente != null ? servicioCliente.getIdServicioCliente() : ""%>">

                                <div class="form-group">
                                    <label>Monto a pagar</label>
                                    <input type="number" step="0.01" name="monto"
                                           value="<%= pago.getMonto() != null ? pago.getMonto() : (servicioCliente != null && servicioCliente.getPrecioFinal() != null ? servicioCliente.getPrecioFinal() : "")%>"
                                           required>
                                </div>

                                <div class="form-group">
                                    <label>Método de pago</label>
                                    <select name="metodo" required>
                                        <option value="">Seleccione método</option>
                                        <% if (metodos != null) {
                                    for (MetodoPago metodo : metodos) {%>
                                        <option value="<%= metodo.name()%>"
                                                <%= pago.getMetodo() != null && pago.getMetodo().equals(metodo) ? "selected" : ""%>>
                                            <%= metodo.name()%>
                                        </option>
                                        <% }
                                }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Referencia / comprobante</label>
                                    <input type="text" name="comprobanteUrl"
                                           value="<%= pago.getComprobanteUrl() != null ? pago.getComprobanteUrl() : ""%>"
                                           placeholder="Código de operación, referencia o enlace">
                                </div>

                                <div class="form-group">
                                    <label>Observaciones</label>
                                    <input type="text" name="observaciones"
                                           value="<%= pago.getObservaciones() != null ? pago.getObservaciones() : ""%>"
                                           placeholder="Notas adicionales del pago">
                                </div>

                                <button type="submit" class="checkout-btn">Confirmar pago</button>
                            </form>
                        </div>

                        <div class="summary-card">
                            <h3>Resumen del servicio</h3>

                            <div class="summary-row">
                                <span>ID contratación</span>
                                <strong><%= servicioCliente != null ? servicioCliente.getIdServicioCliente() : "-"%></strong>
                            </div>

                            <div class="summary-row">
                                <span>Estado</span>
                                <strong><%= servicioCliente != null ? servicioCliente.getEstado() : "-"%></strong>
                            </div>

                            <div class="summary-row">
                                <span>Fecha inicio</span>
                                <strong><%= servicioCliente != null && servicioCliente.getFechaInicio() != null ? servicioCliente.getFechaInicio() : "-"%></strong>
                            </div>

                            <div class="summary-row">
                                <span>Fecha fin</span>
                                <strong><%= servicioCliente != null && servicioCliente.getFechaFin() != null ? servicioCliente.getFechaFin() : "-"%></strong>
                            </div>

                            <div class="summary-total">
                                <span>Total</span>
                                <span>$<%= servicioCliente != null && servicioCliente.getPrecioFinal() != null ? servicioCliente.getPrecioFinal() : "0.00"%></span>
                            </div>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>


    </body>
</html>