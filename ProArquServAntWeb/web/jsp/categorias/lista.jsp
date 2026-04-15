<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.proarqui.entity.CategoriaServicio"%>

<%
    List<CategoriaServicio> categorias = (List<CategoriaServicio>) request.getAttribute("categorias");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Categorías de Servicios</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
</head>
<body>

<jsp:include page="/INCLUDE/header.jsp" />

<section class="page-section">
    <div class="container">
        <h1 style="margin-bottom: 25px;">Categorías de Servicios</h1>

        <div class="grid-3">
            <% if (categorias != null && !categorias.isEmpty()) { %>
                <% for (CategoriaServicio categoria : categorias) { %>
                    <div class="card">
                        <h3><%= categoria.getNombre() %></h3>
                        <p style="margin-top: 10px;">
                            <%= categoria.getDescripcion() != null ? categoria.getDescripcion() : "Sin descripción" %>
                        </p>
                        <p style="margin-top: 12px;">
                            <strong>Color:</strong> <%= categoria.getColorHex() %>
                        </p>
                    </div>
                <% } %>
            <% } else { %>
                <p>No hay categorías disponibles.</p>
            <% } %>
        </div>
    </div>
</section>

<jsp:include page="/INCLUDE/footer.jsp" />

</body>
</html>