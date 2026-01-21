package es.daw.biblioteca.controllers.autores;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.model.Libro;
import es.daw.biblioteca.repository.AutorDAO;
import es.daw.biblioteca.repository.GenericDAO;
import es.daw.biblioteca.repository.LibroDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@WebServlet("/autores/añadir")
public class AñadirAutorServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger(AñadirAutorServlet.class.getName());

    private GenericDAO<Autor, Integer> autorDAO;

    @Override
    public void init() throws ServletException {
        super.init();

        try {
            autorDAO = new AutorDAO();
        } catch (SQLException e) {
            throw new ServletException("Error inicializando DAO", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.getRequestDispatcher("/autores/formularioAutor.jsp").forward(req, resp);
        } catch (ServletException e) {
            logger.severe(e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nombre = req.getParameter("nombre_autor");

        Autor nuevo = new Autor(nombre);

        try {
            autorDAO.save(nuevo);
        } catch (Exception e) {
            logger.severe(e.getMessage());
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/autores/listar");
    }
}