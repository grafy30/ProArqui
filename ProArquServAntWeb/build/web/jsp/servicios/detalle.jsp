<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.proarqui.entity.Servicio"%>

<%
    Servicio servicio = (Servicio) request.getAttribute("servicio");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Detalle del Servicio</title>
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
                            <% if (servicio != null) { %>
                            <div class="card" style="display:grid; grid-template-columns: 1fr 1fr; gap:30px; align-items:start;">

                                <div>
                                    <% if (servicio.getImagenUrl() != null && !servicio.getImagenUrl().trim().isEmpty()) {%>
                                    <img src="${pageContext.request.contextPath}/<%= servicio.getImagenUrl()%>"
                                         alt="<%= servicio.getNombre()%>"
                                         style="width:100%; height:350px; object-fit:cover; border-radius:12px;">
                                    <% } else { %>
                                    <div style="height:350px; background:#eef2f7; border-radius:12px; display:flex; align-items:center; justify-content:center;">
                                        <span>Sin imagen</span>
                                    </div>
                                    <% }%>
                                </div>

                                <div>
                                    <h1 style="margin-bottom:15px;"><%= servicio.getNombre()%></h1>

                                    <p style="margin-bottom:15px; color:#555;">
                                        <%= servicio.getDescripcion() != null ? servicio.getDescripcion() : "Sin descripción disponible."%>
                                    </p>

                                    <p style="margin-bottom:10px;">
                                        <strong>Precio base:</strong> $<%= servicio.getPrecioBase()%>
                                    </p>

                                    <p style="margin-bottom:20px;">
                                        <strong>Duración estimada:</strong>
                                        <%= servicio.getDuracionEstimadaDias() != null ? servicio.getDuracionEstimadaDias() + " días" : "-"%>
                                    </p>

                                    <div class="btn-group" style="justify-content:flex-start;">
                                        <a class="btn-primary"
                                           href="${pageContext.request.contextPath}/cotizacion/nueva?idServicio=<%= servicio.getIdServicio()%>">
                                            Solicitar cotización
                                        </a>

                                        <a class="btn-secondary"
                                           href="${pageContext.request.contextPath}/servicios">
                                            Volver a servicios
                                        </a>
                                    </div>
                                </div>

                            </div>
                            <% } else { %>
                            <div class="card">
                                <p>Servicio no encontrado.</p>
                            </div>
                            <% }%>
                        </div>
                    </section>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>              
    </body>
</html>