<%@ page contentType="application/vnd.ms-excel" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="es.daw.biblioteca.model.Autor" %>
<%
    List<Autor> autores = (List<Autor>) request.getAttribute("autores");
%>
<table border="1">
    <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
        </tr>
    </thead>
    <tbody>
        <%
            if (autores != null && !autores.isEmpty()) {
                for (Autor a : autores) {
        %>
        <tr>
            <td><%= a.getId() %></td>
            <td><%= a.getName() %></td>
        </tr>
        <%
                }
            }
        %>
    </tbody>
</table>