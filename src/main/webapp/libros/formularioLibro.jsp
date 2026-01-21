<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="es.daw.biblioteca.model.Libro" %>
<%@ page import="es.daw.biblioteca.model.Autor" %>
<%@ page import="es.daw.biblioteca.util.Utils" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nuevo Libro</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }

        .form-container {
            max-width: 600px;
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
    // Si viene a null es insert, si no es update
    Libro libro = (Libro) request.getAttribute("libro");
    boolean esEdicion = libro != null; // true es edición

    String titulo = esEdicion ? "Editar Libro" : "Nuevo Libro";
    String accion = esEdicion ? "editar" : "añadir";
%>


<div class="container">
    <div class="form-container">
        <h2 class="text-center text-primary mb-4"><%= titulo %></h2>

        <%
            // Montar dinámicamente el select y options...
            List<Autor> autores = (List<Autor>) request.getAttribute("autores");
        %>

        <form action="<%=request.getContextPath()%>/libros/<%=accion%>" method="post">
            <%-- Dejamos el input hidden porque aunque no lo vayaamos a modificar, necesitamos obtenerlo
             para hacer el update --%>
            <input type="hidden" name="codigo" value="<%= esEdicion ? libro.getId() : "" %>">
            <div class="mb-3">
                <label for="titulo" class="form-label">Nombre del Libro</label>
                <input type="text" id="titulo" name="titulo" class="form-control" required placeholder="Ej: Bersker"
                       value="<%= esEdicion? libro.getTitle():""%>"/>
            </div>

            <div class="mb-3">
                <label for="id_autor" class="form-label">Autor</label>
                <select id="id_autor" name="id_autor" class="form-control" required>
                    <option value="">Selecciona un autor</option>
                    <% for (Autor autor : autores) { %>
                    <option value="<%= autor.getId() %>"
                            <%= esEdicion && libro.getAuthor_id() == autor.getId() ? "selected" : "" %>>
                        <%= autor.getName() %>
                    </option>
                    <% } %>
                </select>
            </div>

            <div class="mb-3">
                <label for="fecha_publicacion" class="form-label">Fecha de Publicación</label>
                <input type="date" id="fecha_publicacion" name="fecha_publicacion" class="form-control" required
                       value="<%= esEdicion ? libro.getPublication_date() : "" %>"/>
            </div>

            <div class="d-flex justify-content-between">
                <a href="<%= request.getContextPath() %>/libros/listar" class="btn btn-secondary">⬅️ Cancelar</a>
                <button type="submit" class="btn btn-success">💾 Guardar Libro</button>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>