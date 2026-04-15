<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.Servicio"%>

<%
    List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Servicios</title>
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
                            <h1 style="margin-bottom: 30px;">Nuestros Servicios</h1>

                            <div class="grid-3">

                                <% if (servicios != null && !servicios.isEmpty()) { %>

                                <% for (Servicio s : servicios) { %>
                                <div class="card">

                                    <% if (s.getImagenUrl() != null) {%>
                                    <img src="${pageContext.request.contextPath}/<%= s.getImagenUrl()%>"
                                         style="width:100%; height:180px; object-fit:cover; border-radius:10px;">
                                    <% }%>

                                    <h3 style="margin-top:15px;"><%= s.getNombre()%></h3>

                                    <p style="margin-top:10px;">
                                        <%= s.getDescripcion() != null ? s.getDescripcion() : "Sin descripción"%>
                                    </p>

                                    <p style="margin-top:12px;">
                                        <strong>Precio:</strong> $<%= s.getPrecioBase()%>
                                    </p>

                                    <p>
                                        <strong>Duración:</strong>
                                        <%= s.getDuracionEstimadaDias() != null ? s.getDuracionEstimadaDias() + " días" : "-"%>
                                    </p>

                                    <div style="margin-top:15px;">
                                        <a class="btn-primary"
                                           href="${pageContext.request.contextPath}/servicio-detalle?id=<%= s.getIdServicio()%>">
                                            Ver detalle
                                        </a>
                                    </div>

                                </div>
                                <% } %>

                                <% } else { %>
                                <p>No hay servicios disponibles.</p>
                                <% }%>

                            </div>
                        </div>
                    </section>
                </main>
                <jsp:include page="/INCLUDE/footer.jsp" />
            </div>
        </div>





    </body>
</html>