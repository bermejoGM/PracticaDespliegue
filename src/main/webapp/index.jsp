<%@ page import="java.net.URLDecoder" %>
<%@ page import="es.daw.biblioteca.repository.UsuarioDAO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Biblioteca JDBC</title>
    <meta http-equiv="refresh" content="1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #f0f4f8, #e6ebef);
            font-family: 'Segoe UI', sans-serif;
        }

        .hero {
            text-align: center;
            padding: 3rem 1rem;
        }

        .hero h1 {
            font-weight: 700;
            color: #0d6efd;
        }

        .card-container {
            display: flex;
            justify-content: center;
            gap: 2rem;
            flex-wrap: wrap;
        }

        .card {
            width: 280px;
            border: none;
            border-radius: 1rem;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
            transition: transform 0.2s ease-in-out;
        }

        .btn-custom {
            border-radius: 20px;
        }

        footer {
            text-align: center;
            color: #888;
            margin-top: 3rem;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <section class="hero">
        <%
            UsuarioDAO uDAO = new UsuarioDAO();
            String email = "";
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie c : cookies) {
                    // Comprobamos si la cookie "email" existe y si el email está registrado en la base de datos
                    if ("email".equals(c.getName()) && uDAO.emailExists(URLDecoder.decode(c.getValue(), "UTF-8").trim())) {
                        // Las cookies no aceptan espacios en blanco en medio de una cadena, por lo que
                        // es necesario usar un encoder que codifique ese espacio en blanco para que pueda aceptarlo
                        email = URLDecoder.decode(c.getValue(), "UTF-8").trim();
                        email = ", Bienvenido: " + email;
                        break;
                    }
                }
            }
        %>
        <h1>📚 Biblioteca JDBC<%=email%>
        </h1>
        <p class="lead text-secondary">Gestión sencilla de autores y libros</p>
        <div class="text-center my-2">
            <span class="text-muted">🕐 Hora actual del servidor:</span>
            <span class="clock" style="font-family: 'Courier New', monospace; font-size:1.3rem; color:#0d6efd;">
                <%= request.getAttribute("horaActual") %>
            </span>
        </div>
    </section>

    <div class="card-container">
        <!-- Card de Libros -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title text-primary">📖 Libros</h4>
                <p class="card-text text-muted">Consulta, añade o edita libros de la biblioteca.</p>
                <a href="<%= request.getContextPath() %>/libros/listar" class="btn btn-primary btn-custom">
                    Gestionar Libros
                </a>
            </div>
        </div>

        <!-- Card de Autores -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title text-danger">✍️ Autores</h4>
                <p class="card-text text-muted">Administra el catálogo de autores registrados.</p>
                <a href="<%= request.getContextPath() %>/autores/listar" class="btn btn-danger btn-custom">
                    Gestionar Autores
                </a>
            </div>
        </div>

        <!-- Card de Exportar -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title text-success">📃 Exportar a .XLS</h4>
                <p class="card-text text-muted">Exporta los datos a un archivo .xls</p>
                <%-- Cuando se haga click en exportar, se ejecutará directamente el archivo jsp, sin pasar por el servlet --%>
                <a href="<%= request.getContextPath() %>/exportarXLS.jsp" class="btn btn-success btn-custom">
                    Exportar a .XLS
                </a>
            </div>
        </div>

        <!-- Card de Cabeceras -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title text-warning">🛏️ Cabeceras</h4>
                <p class="card-text text-muted">Muestra las cabeceras</p>
                <a href="<%= request.getContextPath() %>/cabeceras.jsp" class="btn btn-warning btn-custom text-dark">
                    Mostrar Cabeceras
                </a>
            </div>
        </div>

        <!-- Card de Inicio de Sesion (se guarda en Cookie) -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title">🍪 Inicio de Sesion (cookies)</h4>
                <p class="card-text text-muted">Inicia sesion</p>
                <a href="<%= request.getContextPath() %>/cookies.jsp"
                   class="btn btn-secondary btn-custom text-light">
                    Iniciar Sesion
                </a>
            </div>
        </div>

        <!-- Card de Registro en Base de Datos -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title">⬇️ Registro</h4>
                <p class="card-text text-muted">Se registra un usuario y se guarda en la base de datos</p>
                <a href="<%= request.getContextPath() %>/registro.jsp"
                   class="btn btn-secondary btn-custom text-light">
                    Registrarse
                </a>
            </div>
        </div>
    </div>
    <footer>
        <hr>
        <p class="small">Desarrollado con Servlets + JSP + JDBC + Cabeceras + Exportar a .xls + Cookies</p>
    </footer>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
