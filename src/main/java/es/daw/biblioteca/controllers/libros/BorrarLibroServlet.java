package es.daw.biblioteca.controllers.libros;

import es.daw.biblioteca.model.Libro;
import es.daw.biblioteca.repository.GenericDAO;
import es.daw.biblioteca.repository.LibroDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/libros/borrar")
public class BorrarLibroServlet extends HttpServlet {
    private GenericDAO<Libro, Integer> lDAO;
    private static final String COOKIE_NAME = "favoritos";
    private static final String SEPARADOR = ",";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            lDAO = new LibroDAO();
            int codigoBorrar = Integer.parseInt(req.getParameter("codigo"));

            // Borrar el libro de la base de datos
            lDAO.delete(codigoBorrar);

            // Eliminar el libro de favoritos si estaba ahí
            eliminarDeFavoritos(req, resp, String.valueOf(codigoBorrar));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        resp.sendRedirect(req.getContextPath() + "/libros/listar");
    }

    private void eliminarDeFavoritos(HttpServletRequest req, HttpServletResponse resp, String libroId) throws IOException {
        List<String> favoritos = obtenerFavoritos(req);

        // Si el libro está en favoritos, eliminarlo
        if (favoritos.contains(libroId)) {
            favoritos.remove(libroId);
            guardarFavoritos(resp, favoritos, req.getContextPath());
        }
    }

    private List<String> obtenerFavoritos(HttpServletRequest req) {
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (COOKIE_NAME.equals(cookie.getName())) {
                    try {
                        String valor = URLDecoder.decode(cookie.getValue(), "UTF-8");
                        if (!valor.isEmpty()) {
                            return new ArrayList<>(Arrays.asList(valor.split(SEPARADOR)));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return new ArrayList<>();
    }

    private void guardarFavoritos(HttpServletResponse resp, List<String> favoritos, String contextPath) throws IOException {
        String valor = String.join(SEPARADOR, favoritos);
        String valorCodificado = URLEncoder.encode(valor, "UTF-8");

        Cookie cookie = new Cookie(COOKIE_NAME, valorCodificado);
        cookie.setMaxAge(60 * 60 * 24 * 30); // 30 días
        cookie.setPath(contextPath);
        resp.addCookie(cookie);
    }
}
