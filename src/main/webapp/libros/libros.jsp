<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="es.daw.biblioteca.model.Libro" %>
<%@ page import="es.daw.biblioteca.model.Autor" %>
<%@ page import="es.daw.biblioteca.util.Utils" %>
<%@ page import="es.daw.biblioteca.controllers.libros.FavoritoLibroServlet" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Libros</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .table-custom tbody tr:nth-child(odd) {
            background-color: #f8f9fa;
        }

        .table-custom tbody tr:nth-child(even) {
            background-color: #e9f2fa;
        }

        .table-custom tbody tr:hover {
            background-color: #d0e7f9;
        }

        .btn-favorito {
            background: none;
            border: none;
            font-size: 1.5rem;
            cursor: pointer;
            padding: 0;
        }

        .favorito-activo {
            color: #ffc107;
        }

        .favorito-inactivo {
            color: #6c757d;
        }
    </style>
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="text-primary mb-0">📦 Libros disponibles</h2>
        <div>
            <a href="<%=request.getContextPath()%>/libros/listar" class="btn btn-info me-2">📚 Todos</a>
            <a href="<%=request.getContextPath()%>/libros/listar?filtro=favoritos" class="btn btn-warning me-2">❤️ Favoritos</a>
            <a href="<%=request.getContextPath()%>/libros/añadir" class="btn btn-success">➕ Añadir libro</a>
        </div>
    </div>

    <%
        List<Libro> libros = (List<Libro>) request.getAttribute("libros");
        List<Autor> autores = (List<Autor>) request.getAttribute("autores");
        List<String> favoritos = FavoritoLibroServlet.obtenerListaFavoritos(request);
        // Obtener parámetro de filtro
        String filtro = request.getParameter("filtro");

        // Filtrar libros si se solicita
        if ("favoritos".equals(filtro) && libros != null) {
            List<Libro> librosFiltrados = new ArrayList<>();
            for (Libro libro : libros) {
                if (favoritos.contains(String.valueOf(libro.getId()))) {
                    librosFiltrados.add(libro);
                }
            }
            libros = librosFiltrados;
        }

        if (libros != null && !libros.isEmpty()) {
    %>
    <div class="table-responsive">
        <table class="table table-bordered table-custom">
            <thead class="table-dark">
            <tr>
                <th scope="col">Titulo</th>
                <th scope="col">Autor</th>
                <th scope="col">Fecha de Fabricacion</th>
                <th scope="col">Editar</th>
                <th scope="col">Borrar</th>
                <th scope="col">Favorito</th>
            </tr>
            </thead>
            <tbody>
            <%
                for (Libro l : libros) {
                    String nombreAut = Utils.obtenerNombreAutor(autores, l.getAuthor_id());
                    String libroIdStr = String.valueOf(l.getId());
                    // Comprobar en cada libro si es favorito o no
                    boolean esFavorito = favoritos.contains(libroIdStr);
            %>
            <tr>
                <td><%= l.getTitle() %>
                </td>
                <td><%= nombreAut %>
                </td>
                <td><%= l.getPublication_date() %>
                </td>
                <td>
                    <form action="<%=request.getContextPath()%>/libros/editar" method="get">
                        <input type="hidden" name="codigo" value="<%= l.getId() %>">
                        <button type="submit" class="btn btn-warning btn-sm">✏️</button>
                    </form>
                </td>
                <%-- Comprueba si el libro a borrar esta en favoritos y cambia el mensaje del alert --%>
                <td>
                    <%
                        boolean esFavoritoBorrar = favoritos.contains(String.valueOf(l.getId()));
                        String mensajeBorrar = esFavoritoBorrar
                                ? "¿Estás seguro que quieres borrar el libro? Está en tus favoritos"
                                : "¿Seguro que deseas borrar este libro?";
                    %>
                    <form action="<%=request.getContextPath()%>/libros/borrar" method="post"
                          onsubmit="return confirm('<%= mensajeBorrar %>');">
                        <input type="hidden" name="codigo" value="<%= l.getId() %>">
                        <button type="submit" class="btn btn-danger btn-sm">🗑️</button>
                    </form>
                </td>
                <%-- Favoritos --%>
                <td>
                    <form action="<%=request.getContextPath()%>/libros/favorito" method="post" style="display: inline;">
                        <%-- Esto solo sirve para coger el id del libro y poder saber cual es --%>
                        <input type="hidden" name="libroId" value="<%= l.getId() %>">
                        <input type="hidden" name="accion" value="<%= esFavorito ? "eliminar" : "agregar" %>">
                        <button type="submit" class="btn-favorito <%= esFavorito ? "true" : "false" %>"
                        <%-- Esto hace que cuando estés con el raton encima del corazon,
                         te diga si añadir a favorito o eliminar de favorito, meramente estetico --%>
                                title="<%= esFavorito ? "Quitar de favoritos" : "Añadir a favoritos" %>">
                            <%= esFavorito ? "❤️" : "🤍" %>
                        </button>
                    </form>
                </td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>

    <% } else { %>
    <div class="alert alert-warning" role="alert">
        ⚠️ No hay libros disponibles
    </div>
    <% } %>

    <div class="mt-4">
        <a href="<%= request.getContextPath() %>/" class="btn btn-secondary">⬅️ Volver al inicio</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
