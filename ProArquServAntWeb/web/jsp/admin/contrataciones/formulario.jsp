<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.Cliente"%>
<%@page import="com.proarqui.entity.Servicio"%>
<%@page import="com.proarqui.entity.Personal"%>
<%@page import="com.proarqui.entity.ServicioCliente"%>
<%@page import="com.proarqui.enums.EstadoServicioCliente"%>

<%
    String modo = (String) request.getAttribute("modo");
    ServicioCliente servicioCliente = (ServicioCliente) request.getAttribute("servicioCliente");
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
    List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
    List<Personal> personal = (List<Personal>) request.getAttribute("personal");
    EstadoServicioCliente[] estados = (EstadoServicioCliente[]) request.getAttribute("estados");
    String error = (String) request.getAttribute("error");

    if (servicioCliente == null) {
        servicioCliente = new ServicioCliente();
    }

    boolean esEdicion = "editar".equals(modo);
    String actionUrl = esEdicion
            ? request.getContextPath() + "/admin/contrataciones/actualizar"
            : request.getContextPath() + "/admin/contrataciones/guardar";
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title><%= esEdicion ? "Editar Contratación" : "Nueva Contratación"%></title>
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
                        <div class="auth-card" style="max-width: 780px;">
                            <h1><%= esEdicion ? "Editar Contratación" : "Nueva Contratación"%></h1>

                            <% if (error != null) {%>
                            <div class="alert-error"><%= error%></div>
                            <% }%>

                            <form method="post" action="<%= actionUrl%>">
                                <% if (esEdicion) {%>
                                <input type="hidden" name="idServicioCliente" value="<%= servicioCliente.getIdServicioCliente()%>">
                                <% } %>

                                <div class="form-group">
                                    <label>Cliente</label>
                                    <select name="idCliente" required style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <option value="">Seleccione cliente</option>
                                        <% if (clientes != null) {
                                    for (Cliente c : clientes) {%>
                                        <option value="<%= c.getIdUsuario()%>"
                                                <%= servicioCliente.getIdCliente() != null && servicioCliente.getIdCliente().equals(c.getIdUsuario()) ? "selected" : ""%>>
                                            <%= c.getNombre() != null ? c.getNombre() : "Cliente sin nombre"%> (ID: <%= c.getIdUsuario()%>)
                                        </option>
                                        <% }
                                } %>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Servicio</label>
                                    <select name="idServicio" id="selectServicio" required  style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <option value="">Seleccione servicio</option>
                                        <% if (servicios != null) {
                                    for (Servicio s : servicios) {%>
                                        <option value="<%= s.getIdServicio()%>"
                                                data-precio="<%= s.getPrecioBase()%>"
                                                <%= servicioCliente.getIdServicio() != null && servicioCliente.getIdServicio().equals(s.getIdServicio()) ? "selected" : ""%>>
                                            <%= s.getNombre()%>
                                        </option>
                                        <% }
                                } %>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Personal asignado</label>
                                    <select name="idPersonalAsignado" style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <option value="">Seleccione personal</option>
                                        <% if (personal != null) {
                                    for (Personal p : personal) {%>
                                        <option value="<%= p.getIdPersonal()%>"
                                                <%= servicioCliente.getIdPersonalAsignado() != null && servicioCliente.getIdPersonalAsignado().equals(p.getIdPersonal()) ? "selected" : ""%>>
                                            <%= p.getNombres()%> - <%= p.getCargo() != null ? p.getCargo() : "Sin cargo"%>
                                        </option>
                                        <% }
                                }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>ID Venta/Contrato (opcional)</label>
                                    <input type="number" name="idVenta" value="<%= servicioCliente.getIdVenta() != null ? servicioCliente.getIdVenta() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Fecha inicio</label>
                                    <input type="date" name="fechaInicio" value="<%= servicioCliente.getFechaInicio() != null ? servicioCliente.getFechaInicio().toString() : ""%>">

                                </div>

                                <div class="form-group">
                                    <label>Fecha fin</label>
                                    <input type="date" name="fechaFin" value="<%= servicioCliente.getFechaFin() != null ? servicioCliente.getFechaFin().toString() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Estado</label>
                                    <select name="estado" required style="width:100%; padding:12px; border:1px solid #dcdcdc; border-radius:8px;">
                                        <% if (estados != null) {
                                    for (EstadoServicioCliente e : estados) {%>
                                        <option value="<%= e.name()%>"
                                                <%= servicioCliente.getEstado() != null && servicioCliente.getEstado().equals(e) ? "selected" : ""%>>
                                            <%= e.name()%>
                                        </option>
                                        <% }
                                }%>
                                    </select>
                                </div>

                                <div class="form-group">
                                    <label>Precio final</label>
                                    <input type="number" step="0.01" name="precioFinal" value="<%= servicioCliente.getPrecioFinal() != null ? servicioCliente.getPrecioFinal() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Detalles</label>
                                    <input type="text" name="detalles" value="<%= servicioCliente.getDetalles() != null ? servicioCliente.getDetalles() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Calificación</label>
                                    <input type="number" name="calificacion" min="1" max="5" value="<%= servicioCliente.getCalificacion() != null ? servicioCliente.getCalificacion() : ""%>">
                                </div>

                                <div class="form-group">
                                    <label>Comentarios</label>
                                    <input type="text" name="comentarios" value="<%= servicioCliente.getComentarios() != null ? servicioCliente.getComentarios() : ""%>">
                                </div>

                                <button type="submit" class="btn-primary">
                                    <%= esEdicion ? "Actualizar contratación" : "Guardar contratación"%>
                                </button>
                            </form>
                        </div>
                    </div>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>                
        <script>
            const selectServicio = document.getElementById("selectServicio");
            const inputPrecio = document.querySelector("input[name='precioFinal']");

            function actualizarPrecioDesdeServicio() {
                const selected = selectServicio.options[selectServicio.selectedIndex];
                const precio = selected.getAttribute("data-precio");

                if (precio && inputPrecio && !inputPrecio.value) {
                    inputPrecio.value = precio;
                }
            }

            if (selectServicio && inputPrecio) {
                selectServicio.addEventListener("change", function () {
                    const selected = this.options[this.selectedIndex];
                    const precio = selected.getAttribute("data-precio");

                    if (precio) {
                        inputPrecio.value = precio;
                    }
                });

                actualizarPrecioDesdeServicio();
            }
        </script>
    </body>

</html>