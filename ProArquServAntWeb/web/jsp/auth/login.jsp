<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Iniciar sesión</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">
        <script src="https://accounts.google.com/gsi/client" async defer></script>
        <meta name="google-signin-client_id" content="183989480001-82oluc7tp5mkatv05hg2f1tjhdtdhr3s.apps.googleusercontent.com">
    </head>
    <body>
        <jsp:include page="/INCLUDE/header.jsp" />
        <div class="auth-container">
            <div class="auth-card">
                <h1>Iniciar sesión</h1>

                <% String error = (String) request.getAttribute("error"); %>
                <% if (error != null) {%>
                <div class="alert-error"><%= error%></div>
                <% }%>

                <form method="post" action="${pageContext.request.contextPath}/login">
                    <div class="form-group">
                        <label>Correo</label>
                        <input type="email" name="email" value="<%= request.getAttribute("oldEmail") != null ? request.getAttribute("oldEmail") : ""%>" required>
                    </div>

                    <div class="form-group">
                        <label>Contraseña</label>
                        <input type="password" name="password" required>
                    </div>

                    <button type="submit" class="btn-primary">Ingresar</button>
                </form>

                <div id="g_id_onload"
                     data-client_id="183989480001-82oluc7tp5mkatv05hg2f1tjhdtdhr3s.apps.googleusercontent.com"
                     data-callback="handleCredentialResponse">
                </div>

                <p class="auth-link">
                    Or
                </p>
                <div class="g_id_signin"
                     data-type="standard"
                     data-size="large"
                     data-theme="outline"
                     data-text="sign_in_with"
                     data-shape="rectangular"
                     data-logo_alignment="left">
                </div>

                <p class="auth-link">
                    ¿No tienes cuenta?
                    <a href="${pageContext.request.contextPath}/register">Crear cuenta</a>
                </p>

                <script>
                    function handleCredentialResponse(response) {
                        console.log("Google response completa:", response);
                        console.log("Credential:", response.credential);

                        const credential = response.credential;

                        fetch("${pageContext.request.contextPath}/google-login", {
                            method: "POST",
                            headers: {
                                "Content-Type": "application/x-www-form-urlencoded"
                            },
                            body: "credential=" + encodeURIComponent(credential)
                        })
                                .then(async res => {
                                    const text = await res.text();
                                    console.log("STATUS:", res.status);
                                    console.log("RESPUESTA SERVIDOR:", text);

                                    if (!res.ok) {
                                        throw new Error("HTTP " + res.status + " -> " + text);
                                    }

                                    return JSON.parse(text);
                                })
                                .then(data => {
                                    if (data.success) {
                                        window.location.href = data.redirect;
                                    } else {
                                        alert(data.message || "Error al iniciar sesión con Google");
                                    }
                                })
                                .catch(error => {
                                    console.error("Error en Google Login:", error);
                                    alert(error.message);
                                });
                    }
                </script>
                <script>
                    console.log("ORIGIN REAL:", window.location.origin);
                    console.log("URL REAL:", window.location.href);
                </script>
            </div>
        </div>

        <jsp:include page="/INCLUDE/footer.jsp" />

    </body>
</html>