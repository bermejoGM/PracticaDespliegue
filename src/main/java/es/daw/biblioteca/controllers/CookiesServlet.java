package es.daw.biblioteca.controllers;

import es.daw.biblioteca.model.Usuario;
import es.daw.biblioteca.repository.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.Optional;

@WebServlet("/cookies")
public class CookiesServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        try {
            usuarioDAO = new UsuarioDAO();
        } catch (Exception e) {
            throw new ServletException("Error al inicializar UsuarioDAO", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // Validación: Campos vacíos
        if (email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

            req.setAttribute("error", "Todos los campos son obligatorios");
            req.setAttribute("email", email);
            req.getRequestDispatcher("/cookies.jsp").forward(req, resp);
            return;
        }

        try {
            // Buscar usuario por email en la base de datos
            Optional<Usuario> usuarioOpt = usuarioDAO.findByEmail(email.trim().toLowerCase());

            // Usuario no encontrado
            if (usuarioOpt.isEmpty()) {
                req.setAttribute("error", "Email o contraseña incorrectos");
                req.setAttribute("email", email);
                req.getRequestDispatcher("/cookies.jsp").forward(req, resp);
                return;
            }

            Usuario usuario = usuarioOpt.get();

            // Verificar la contraseña
            if (!password.equals(usuario.getPassword())) {
                // Contraseña incorrecta
                req.setAttribute("error", "Email o contraseña incorrectos");
                req.setAttribute("email", email);
                req.getRequestDispatcher("/cookies.jsp").forward(req, resp);
                return;
            }

            String emailEncoder = URLEncoder.encode(usuario.getEmail(), "UTF-8");
            Cookie emailCookie = new Cookie("email", emailEncoder);
            emailCookie.setMaxAge(60 * 60 * 24 * 7); // 7 días
            emailCookie.setPath(req.getContextPath());
            resp.addCookie(emailCookie);

            // Guardar en sesión también
            HttpSession session = req.getSession(true);
            session.setAttribute("usuarioEmail", usuario.getEmail());
            session.setAttribute("mensajeExito", "¡Bienvenido, " + usuario.getEmail() + "!");

        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Error al procesar el login: " + e.getMessage());
            req.setAttribute("email", email);
            req.getRequestDispatcher("/cookies.jsp").forward(req, resp);
        }

        // Redirigir al inicio
        resp.sendRedirect(req.getContextPath() + "/");
    }
}
