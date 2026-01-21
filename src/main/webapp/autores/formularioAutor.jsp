<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="es.daw.biblioteca.model.Autor" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cambiar Nombre del Autor</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .form-container {
            max-width: 400px;
            margin: 3rem auto;
            padding: 2rem;
            border-radius: 1rem;
            background: #fff;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }
    </style>
</head>
<body>

<%
    Autor autor = (Autor) request.getAttribute("autor");
    boolean esEdicion = autor != null;
    String titulo = esEdicion ? "Editar Autor" : "Nuevo Autor";
    String accion = esEdicion ? "editar" : "añadir";
%>

<div class="container">
    <div class="form-container">
        <h2 class="text-center text-primary mb-4"><%= titulo %></h2>
        <form action="<%=request.getContextPath()%>/autores/<%=accion%>" method="post">
            <input type="hidden" name="id" value="<%= esEdicion ? autor.getId() : "" %>">
            <div class="mb-3">
                <label for="nombre_autor" class="form-label">Nombre del Autor</label>
                <input type="text" id="nombre_autor" name="nombre_autor" class="form-control" required
                       placeholder="Ej: Kentaro Miura"
                       value="<%= esEdicion ? autor.getName() : "" %>"/>
            </div>
            <div class="d-flex justify-content-between">
                <a href="<%= request.getContextPath() %>/autores/listar" class="btn btn-secondary">⬅️ Cancelar</a>
                <button type="submit" class="btn btn-success">💾 Guardar Autor</button>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
