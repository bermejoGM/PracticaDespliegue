package es.daw.biblioteca.controllers;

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

// Si quieres poner varias direcciones, poner {}
@WebServlet({"/exportar/autores", "/exportar/libros", "/exportarXLS"})
public class ExportarXLSServlet extends HttpServlet {
    private GenericDAO<Libro, Integer> libroDAO;
    private GenericDAO<Autor, Integer> autorDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            libroDAO = new LibroDAO();
            autorDAO = new AutorDAO();
        } catch (SQLException e) {
            throw new RuntimeException("ERROR al inicializar los DAOs: " + e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        switch (path) {
            case "/exportar/libros":
                try {
                    List<Libro> libros = libroDAO.findAll();
                    List<Autor> autores = autorDAO.findAll();

                    resp.setContentType("application/vnd.ms-excel");
                    resp.setHeader("Content-Disposition", "attachment; filename=libros.xls");

                    req.setAttribute("libros", libros);
                    req.setAttribute("autores", autores);
                    getServletContext().getRequestDispatcher("/libros/exportarLibros.jsp").forward(req, resp);
                } catch (SQLException e) {
                    throw new RuntimeException("Ha ocurrido un error exportando el archivo: " + e);
                }
                break;
            case "/exportar/autores":
                try {
                    List<Autor> autores = autorDAO.findAll();

                    resp.setContentType("application/vnd.ms-excel");
                    resp.setHeader("Content-Disposition", "attachment; filename=autores.xls");

                    req.setAttribute("autores", autores);
                    getServletContext().getRequestDispatcher("/autores/exportarAutores.jsp").forward(req, resp);
                } catch (SQLException e) {
                    throw new RuntimeException("Ha ocurrido un error exportando el archivo: " + e);
                }
                break;
        }

        // Como no tenemos que devolver nada al index.jsp, no hacemos el forward
        // (getServletContext().getRequestDispatcher("...").forward(request, response);
    }
}
