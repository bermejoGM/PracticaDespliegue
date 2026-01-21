package es.daw.biblioteca.controllers.libros;

import java.io.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.model.Libro;
import es.daw.biblioteca.repository.AutorDAO;
import es.daw.biblioteca.repository.GenericDAO;
import es.daw.biblioteca.repository.LibroDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/libros/listar")
public class ListarLibrosServlet extends HttpServlet {

    private static final Logger log =  Logger.getLogger(ListarLibrosServlet.class.getName());

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        List<Libro> libros = new ArrayList<>();
        List<Autor> autores = new ArrayList<>();

        try {
            GenericDAO<Libro, Integer> lDAO = new LibroDAO();
            GenericDAO<Autor, Integer> aDAO = new AutorDAO();

            libros =  lDAO.findAll();
            autores = aDAO.findAll();

            libros.forEach(libro -> log.info(libro.toString()));
            autores.forEach(autor -> log.info(autor.toString()));
        }catch (SQLException e){
            log.severe(e.getMessage());
        }

        // Obtener parámetro de filtro
        String filtro = request.getParameter("filtro");

        // Filtrar libros favoritos si se solicita
        if ("favoritos".equals(filtro)) {
            List<String> favoritos = FavoritoLibroServlet.obtenerListaFavoritos(request);
            List<Libro> librosFavoritos = new ArrayList<>();

            for (Libro libro : libros) {
                if (favoritos.contains(String.valueOf(libro.getId()))) {
                    librosFavoritos.add(libro);
                }
            }

            libros = librosFavoritos;
        }

        // SI PASA POR AQUI, NO HAN SALTADO EXCEPCIONES NI SE HA FILTRADO POR FAVORITOS
        // Y MUESTRA TODOS LOS LIBROS QUE HAYA EN LA BASE DE DATOS
        // Redireccionar al jsp de libros.jsp

        request.setAttribute("libros", libros);
        request.setAttribute("autores", autores);

        // Si no se importa la ServletException no furula el foward !!!
        getServletContext().getRequestDispatcher("/libros/libros.jsp").forward(request, response);
    }
}