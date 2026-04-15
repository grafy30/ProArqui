<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>ProArqui - Servicios de Arquitectura</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    </head>
    <body>

        <jsp:include page="/INCLUDE/header.jsp" />

        <section class="hero">
            <div class="container">
                <h1>Diseñamos y construimos tus ideas</h1>
                <p>
                    En ProArqui ofrecemos servicios de arquitectura, diseño, remodelación,
                    pintado y cotización profesional para proyectos residenciales y comerciales.
                </p>

                <div class="btn-group">
                    <a class="btn-primary" href="${pageContext.request.contextPath}/register">Crear cuenta</a>
                    <a class="btn-secondary" href="${pageContext.request.contextPath}/login">Iniciar sesión</a>
                    <a class="btn-secondary" href="${pageContext.request.contextPath}/categorias">Ver categorías</a>
                    <a class="btn-secondary" href="${pageContext.request.contextPath}/servicios">
                        Ver servicios
                    </a>
                </div>
            </div>
        </section>

        <section class="page-section">
            <div class="container">
                <div class="grid-3">
                    <div class="card">
                        <h3>Diseño Arquitectónico</h3>
                        <p>Proyectos funcionales, modernos y adaptados a tus necesidades.</p>
                        <p style="margin-top: 12px;">
                            <a class="btn-secondary" href="${pageContext.request.contextPath}/categorias">Explorar</a>
                        </p>
                    </div>
                    <div class="card">
                        <h3>Remodelación</h3>
                        <p>Transformamos tus espacios con planificación y calidad profesional.</p>
                        <p style="margin-top: 12px;">
                            <a class="btn-secondary" href="${pageContext.request.contextPath}/categorias">Explorar</a>
                        </p>
                    </div>
                    <div class="card">
                        <h3>Cotización Rápida</h3>
                        <p>Solicita presupuestos y recibe seguimiento de tus proyectos.</p>
                        <p style="margin-top: 12px;">
                            <a class="btn-secondary" href="${pageContext.request.contextPath}/categorias">Explorar</a>
                        </p>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="/INCLUDE/footer.jsp" />

    </body>
</html>