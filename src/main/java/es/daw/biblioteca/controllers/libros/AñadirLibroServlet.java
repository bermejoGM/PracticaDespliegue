package es.daw.biblioteca.controllers.libros;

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

@WebServlet("/libros/añadir")
public class AñadirLibroServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger(AñadirLibroServlet.class.getName());

    private GenericDAO<Libro, Integer> libroDAO;
    private GenericDAO<Autor, Integer> autorDAO;

    @Override
    public void init() throws ServletException {
        super.init();

        try {
            libroDAO = new LibroDAO();
            autorDAO = new AutorDAO();
        } catch (SQLException e) {
            throw new ServletException("Error inicializando DAO", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Autor> autores = new ArrayList<>();
        try {
            autores = autorDAO.findAll();
            req.setAttribute("autores", autores);
            req.getRequestDispatcher("/libros/formularioLibro.jsp").forward(req, resp);
        } catch (SQLException e) {
            logger.severe(e.getMessage());
            req.setAttribute("error", e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String titulo = req.getParameter("titulo");
        int id_autor = Integer.parseInt(req.getParameter("id_autor"));
        String fecha_publicacion = req.getParameter("fecha_publicacion");

        Libro nuevo = new Libro(titulo, id_autor, fecha_publicacion);

        try {
            libroDAO.save(nuevo);
        } catch (Exception e) {
            logger.severe(e.getMessage());
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }

        resp.sendRedirect(req.getContextPath()+"/libros/listar");
    }
}