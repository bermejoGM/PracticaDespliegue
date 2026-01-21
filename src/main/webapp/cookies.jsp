<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Iniciar Sesión - Biblioteca JDBC</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #f0f4f8, #e6ebef);
            font-family: 'Segoe UI', sans-serif;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .hero {
            text-align: center;
            padding: 2rem 1rem;
        }

        .hero h1 {
            font-weight: 700;
            color: #0d6efd;
        }

        .card {
            max-width: 450px;
            width: 100%;
            border: none;
            border-radius: 1rem;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
        }

        .btn-custom {
            border-radius: 20px;
        }

        .form-label {
            font-weight: 500;
            color: #495057;
        }

        .form-control:focus {
            border-color: #0d6efd;
            box-shadow: 0 0 0 0.2rem rgba(13, 110, 253, 0.25);
        }

        footer {
            text-align: center;
            color: #888;
            margin-top: 2rem;
        }

        .back-link {
            text-decoration: none;
            color: #0d6efd;
            font-size: 0.9rem;
        }

        .back-link:hover {
            text-decoration: underline;
        }

        .is-invalid {
            border-color: #dc3545;
        }

        .register-link {
            text-align: center;
            margin-top: 1rem;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-12">
            <section class="hero">
                <h1>📚 Iniciar Sesión</h1>
                <p class="lead text-secondary">Accede a tu cuenta de Biblioteca JDBC</p>
            </section>

            <div class="card mx-auto">
                <div class="card-body p-4">
                    <h4 class="card-title text-center text-primary mb-4">🔐 Login</h4>

                    <%-- Obtener atributos del servlet --%>
                    <%
                        String error = (String) request.getAttribute("error");
                        String emailIngresado = (String) request.getAttribute("email");
                        if (emailIngresado == null) emailIngresado = "";
                    %>

                    <%-- Mostrar mensaje de error si existe --%>
                    <% if (error != null) { %>
                    <div class="alert alert-danger alert-dismissible fade show" role="alert">
                        <strong>❌ Error:</strong> <%= error %>
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                    <% } %>

                    <form action="<%= request.getContextPath() %>/cookies" method="post">
                        <div class="mb-3">
                            <label for="email" class="form-label">
                                📧 Email:
                            </label>
                            <input type="email"
                                   class="form-control <%= error != null ? "is-invalid" : "" %>"
                                   id="email"
                                   name="email"
                                   value="<%= emailIngresado %>"
                                   placeholder="correo@ejemplo.com"
                                   required>
                        </div>

                        <div class="mb-4">
                            <label for="password" class="form-label">
                                🔒 Contraseña:
                            </label>
                            <input type="password"
                                   class="form-control"
                                   id="password"
                                   name="password"
                                   placeholder="Ingresa tu contraseña"
                                   required>
                        </div>

                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary btn-lg btn-custom">
                                Iniciar Sesión
                            </button>
                        </div>
                    </form>

                    <div class="register-link">
                        <p class="text-muted">
                            ¿No tienes cuenta?
                            <a href="<%= request.getContextPath() %>/registro.jsp">Regístrate aquí</a>
                        </p>
                    </div>

                    <div class="text-center mt-3">
                        <a href="<%= request.getContextPath() %>/" class="back-link">
                            ← Volver al inicio
                        </a>
                    </div>
                </div>
            </div>

            <footer>
                <p class="small">Desarrollado con Servlets + JSP + JDBC + H2</p>
            </footer>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
