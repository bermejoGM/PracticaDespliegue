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
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/libros/editar")
public class EditarLibroServlet extends HttpServlet {
    private GenericDAO<Autor, Integer> aDAO;
    private GenericDAO<Libro, Integer> lDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            aDAO = new AutorDAO();
            lDAO = new LibroDAO();
        } catch (SQLException ex) {
            throw new ServletException("Error al inicializar los DAO" + ex);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String codigo = req.getParameter("codigo");
        if (codigo == null || codigo.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "El codigo no puede estar vacio");
            return; // Evitamos que se ejecute mas codigo
        }

        try {
            Optional<Libro> libroOpt = lDAO.findById(Integer.parseInt(codigo));
            if (libroOpt.isEmpty()) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "El libro no existe");
            }

            Libro libro = libroOpt.get();
            req.setAttribute("libro", libro);

            List<Autor> autores = aDAO.findAll();
            req.setAttribute("autores", autores);

            getServletContext().getRequestDispatcher("/libros/formularioLibro.jsp").forward(req, resp);
        } catch (SQLException e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("codigo")); // El ID para actualizar es necesario (aunque este AI)
            String titulo = req.getParameter("titulo");
            int codigo_autor = Integer.parseInt(req.getParameter("id_autor"));
            String fecha_publicacion = req.getParameter("fecha_publicacion");

            lDAO.update(new Libro(id, titulo, codigo_autor, fecha_publicacion));
        } catch (SQLException e) {
            req.setAttribute("error", e.getMessage());
            getServletContext().getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
            return; // <<<---- Poner return en todos los catch y a tomar por culo
        }

        resp.sendRedirect(req.getContextPath() + "/libros/listar");
    }
}