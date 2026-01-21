package es.daw.biblioteca.controllers.autores;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.repository.AutorDAO;
import es.daw.biblioteca.repository.GenericDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/autores/borrar")
public class BorrarAutorServlet extends HttpServlet {

    private GenericDAO<Autor, Integer> aDAO;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            aDAO = new AutorDAO();
            int codigoBorrar = Integer.parseInt(req.getParameter("id"));
            aDAO.delete(codigoBorrar);

        } catch (SQLException e) {
            getServletContext().getRequestDispatcher("/error.jsp").forward(req, resp);
        }

        resp.sendRedirect(req.getContextPath() + "/autores/listar");
    }
}