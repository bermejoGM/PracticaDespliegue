package es.daw.biblioteca.controllers.autores;

import es.daw.biblioteca.controllers.libros.ListarLibrosServlet;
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
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@WebServlet("/autores/listar")
public class ListarAutoresServlet extends HttpServlet {
    private static final Logger log =  Logger.getLogger(ListarLibrosServlet.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Autor> autores = new ArrayList<>();

        try {
            GenericDAO<Autor, Integer> aDAO = new AutorDAO();

            autores = aDAO.findAll();

            autores.forEach(autor -> log.info(autor.toString()));
        }catch (SQLException e){
            log.severe(e.getMessage());
        }

        // SI PASA POR AQUI, NO HAN SALTADO EXCEPCIONES
        // Redireccionar al jsp de libros.jsp

        request.setAttribute("autores", autores);
        // Si no se importa la ServletException no furula el foward !!!
        getServletContext().getRequestDispatcher("/autores/autores.jsp").forward(request, response);
    }
}
