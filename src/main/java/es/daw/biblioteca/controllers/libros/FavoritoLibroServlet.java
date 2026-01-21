package es.daw.biblioteca.controllers.libros;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/libros/favorito")
public class FavoritoLibroServlet extends HttpServlet {

    private static final String COOKIE_NAME = "favoritos";
    private static final String SEPARADOR = ",";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String libroId = req.getParameter("libroId");
        String accion = req.getParameter("accion"); // "agregar" o "eliminar"

        if (libroId == null || libroId.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/libros/listar");
            return;
        }

        List<String> favoritos = obtenerFavoritos(req);

        if ("agregar".equals(accion)) {
            if (!favoritos.contains(libroId)) {
                favoritos.add(libroId);
            }
        } else if ("eliminar".equals(accion)) {
            favoritos.remove(libroId);
        }

        guardarFavoritos(resp, favoritos, req.getContextPath());
        resp.sendRedirect(req.getContextPath() + "/libros/listar");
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

    public static List<String> obtenerListaFavoritos(HttpServletRequest req) {
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (COOKIE_NAME.equals(cookie.getName())) {
                    try {
                        String valor = URLDecoder.decode(cookie.getValue(), "UTF-8");  // ✅ CORRECTO: cookie.getValue()
                        if (!valor.isEmpty()) {
                            return Arrays.asList(valor.split(SEPARADOR));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return new ArrayList<>();
    }
}