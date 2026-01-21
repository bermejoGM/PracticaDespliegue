<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Exportar</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <section class="hero">
        <h1>📚 Biblioteca JDBC</h1>
        <p class="lead text-secondary">Gestión sencilla de autores y libros</p>
    </section>

    <div class="card-container">
        <!-- Card de Libros -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title text-primary">📖 Libros</h4>
                <p class="card-text text-muted">Exportalos libros de la biblioteca.</p>
                <a href="<%= request.getContextPath() %>/exportar/libros" class="btn btn-primary btn-custom">
                    Exportar Libros
                </a>
            </div>
        </div>

        <!-- Card de Autores -->
        <div class="card text-center">
            <div class="card-body">
                <h4 class="card-title text-danger">✍️ Autores</h4>
                <p class="card-text text-muted">Exporta el catálogo de autores registrados.</p>
                <a href="<%= request.getContextPath() %>/exportar/autores" class="btn btn-danger btn-custom">
                    Exportar Autores
                </a>
            </div>
        </div>
        <div class="mt-4">
            <a href="<%= request.getContextPath() %>/" class="btn btn-secondary">⬅️ Volver al inicio</a>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
