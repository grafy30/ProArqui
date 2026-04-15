<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Crear cuenta</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
</head>
<body>

<jsp:include page="/INCLUDE/header.jsp" />

<div class="auth-container">
    <div class="auth-card">
        <h1>Crear cuenta</h1>

        <% String error = (String) request.getAttribute("error"); %>
        <% if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/register">
            <div class="form-group">
                <label>Nombres</label>
                <input type="text" name="nombres" value="<%= request.getAttribute("oldNombres") != null ? request.getAttribute("oldNombres") : "" %>" required>
            </div>

            <div class="form-group">
                <label>Nickname</label>
                <input type="text" name="nickname" value="<%= request.getAttribute("oldNickname") != null ? request.getAttribute("oldNickname") : "" %>">
            </div>

            <div class="form-group">
                <label>Correo</label>
                <input type="email" name="email" value="<%= request.getAttribute("oldEmail") != null ? request.getAttribute("oldEmail") : "" %>" required>
            </div>

            <div class="form-group">
                <label>Contraseña</label>
                <input type="password" name="password" required>
            </div>

            <div class="form-group">
                <label>Confirmar contraseña</label>
                <input type="password" name="confirmPassword" required>
            </div>

            <div class="form-group">
                <label>Teléfono</label>
                <input type="text" name="telefono" value="<%= request.getAttribute("oldTelefono") != null ? request.getAttribute("oldTelefono") : "" %>">
            </div>

            <div class="form-group">
                <label>Dirección</label>
                <input type="text" name="direccion" value="<%= request.getAttribute("oldDireccion") != null ? request.getAttribute("oldDireccion") : "" %>">
            </div>

            <div class="form-group">
                <label>Empresa</label>
                <input type="text" name="empresa" value="<%= request.getAttribute("oldEmpresa") != null ? request.getAttribute("oldEmpresa") : "" %>">
            </div>

            <button type="submit" class="btn-primary">Registrarme</button>
        </form>

        <p class="auth-link">
            ¿Ya tienes cuenta?
            <a href="${pageContext.request.contextPath}/login">Inicia sesión</a>
        </p>
    </div>
</div>

<jsp:include page="/INCLUDE/footer.jsp" />

</body>
</html>