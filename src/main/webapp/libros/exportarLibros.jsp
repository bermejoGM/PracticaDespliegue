<%@ page contentType="application/vnd.ms-excel" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="es.daw.biblioteca.model.Libro" %>
<%@ page import="es.daw.biblioteca.model.Autor" %>
<%@ page import="es.daw.biblioteca.util.Utils" %>
<%
    List<Libro> libros = (List<Libro>) request.getAttribute("libros");
    List<Autor> autores = (List<Autor>) request.getAttribute("autores");
%>
<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Título</th>
            <th>Autor</th>
            <th>Fecha de Publicación</th>
        </tr>
    </thead>
    <tbody>
        <%
            if (libros != null && !libros.isEmpty()) {
                for (Libro l : libros) {
                    String nombreAut = Utils.obtenerNombreAutor(autores, l.getAuthor_id());
        %>
        <tr>
            <td><%= l.getId() %></td>
            <td><%= l.getTitle() %></td>
            <td><%= nombreAut %></td>
            <td><%= l.getPublication_date() %></td>
        </tr>
        <%
                }
            }
        %>
    </tbody>
</table>
