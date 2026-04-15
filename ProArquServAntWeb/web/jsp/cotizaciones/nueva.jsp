<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Servicio"%>
<%@page import="com.proarqui.entity.CotizacionServicio"%>

<%
    Servicio servicio = (Servicio) request.getAttribute("servicio");
    CotizacionServicio cotizacion = (CotizacionServicio) request.getAttribute("cotizacion");
    String error = (String) request.getAttribute("error");

    if (cotizacion == null) {
        cotizacion = new CotizacionServicio();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Solicitar Cotización</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
    </head>
    <body>

        <jsp:include page="/INCLUDE/header.jsp" />

        <div class="auth-container">
            <div class="auth-card" style="max-width: 750px;">
                <h1>Solicitar Cotización</h1>

                <% if (servicio != null) {%>
                <p style="margin-bottom: 20px;">
                    <strong>Servicio seleccionado:</strong> <%= servicio.getNombre()%>
                </p>
                <% } %>

                <% if (error != null) {%>
                <div class="alert-error"><%= error%></div>
                <% }%>

                <form method="post" action="${pageContext.request.contextPath}/cotizacion/nueva">
                    <input type="hidden" name="idServicio" value="<%= servicio != null ? servicio.getIdServicio() : ""%>">

                    <div class="form-group">
                        <label>Título del proyecto</label>
                        <input type="text" name="tituloProyecto"
                               value="<%= cotizacion.getTituloProyecto() != null ? cotizacion.getTituloProyecto() : ""%>" required>
                    </div>

                    <div class="form-group">
                        <label>Ubicación</label>
                        <input type="text" name="ubicacion"
                               value="<%= cotizacion.getUbicacion() != null ? cotizacion.getUbicacion() : ""%>" required>
                    </div>

                    <div class="form-group">
                        <label>Presupuesto estimado</label>
                        <input type="number" step="0.01" name="presupuestoEstimado"
                               value="<%= cotizacion.getPresupuestoEstimado() != null ? cotizacion.getPresupuestoEstimado() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Fecha de inicio deseada</label>
                        <input type="date" name="fechaInicioDeseada"
                               value="<%= cotizacion.getFechaInicioDeseada() != null ? cotizacion.getFechaInicioDeseada() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Descripción del proyecto</label>
                        <input type="text" name="descripcionProyecto"
                               value="<%= cotizacion.getDescripcionProyecto() != null ? cotizacion.getDescripcionProyecto() : ""%>" required>
                    </div>

                    <div class="form-group">
                        <label>Área aproximada</label>
                        <input type="number" step="0.01" name="areaAproximada"
                               value="<%= cotizacion.getAreaAproximada() != null ? cotizacion.getAreaAproximada() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Número de ambientes</label>
                        <input type="number" name="numeroAmbientes"
                               value="<%= cotizacion.getNumeroAmbientes() != null ? cotizacion.getNumeroAmbientes() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Servicios adicionales</label>
                        <input type="text" name="serviciosAdicionales"
                               value="<%= cotizacion.getServiciosAdicionales() != null ? cotizacion.getServiciosAdicionales() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Teléfono de contacto</label>
                        <input type="text" name="telefonoContacto"
                               value="<%= cotizacion.getTelefonoContacto() != null ? cotizacion.getTelefonoContacto() : ""%>" required>
                    </div>

                    <div class="form-group">
                        <label>Horario de contacto</label>
                        <input type="text" name="horarioContacto"
                               value="<%= cotizacion.getHorarioContacto() != null ? cotizacion.getHorarioContacto() : ""%>">
                    </div>

                    <div class="form-group">
                        <label>Comentarios adicionales</label>
                        <input type="text" name="comentariosAdicionales"
                               value="<%= cotizacion.getComentariosAdicionales() != null ? cotizacion.getComentariosAdicionales() : ""%>">
                    </div>

                    <button type="submit" class="btn-primary">Enviar cotización</button>
                </form>
            </div>
        </div>

        <jsp:include page="/INCLUDE/footer.jsp" />

    </body>
</html>