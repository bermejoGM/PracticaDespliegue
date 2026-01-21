package es.daw.biblioteca.controllers;

import es.daw.biblioteca.model.Usuario;
import es.daw.biblioteca.repository.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        // Inicializar el DAO cuando se carga el servlet
        try {
            usuarioDAO = new UsuarioDAO();
        } catch (Exception e) {
            throw new ServletException("Error al inicializar UsuarioDAO", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Aquí iría la lógica para manejar el registro de un nuevo usuario
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // Guardar en la base de datos el nuevo usuario
        try {
            // Verificar si el email ya existe
            if (usuarioDAO.emailExists(email.trim().toLowerCase())) {
                req.setAttribute("error", "Este email ya está registrado. Por favor, usa otro email.");
                req.setAttribute("email", email);
                req.getRequestDispatcher("/registro.jsp").forward(req, resp);
                return;
            }

            // Crear el objeto Usuario
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setEmail(email.trim());
            nuevoUsuario.setPassword(password); // En producción, hashear la contraseña

            // Guardar en la base de datos usando el DAO
            usuarioDAO.save(nuevoUsuario);

            resp.sendRedirect(req.getContextPath() + "/");

        } catch (SQLException e) {
            // Error al guardar en la base de datos
            e.printStackTrace();
            req.setAttribute("error", "Error al registrar el usuario: " + e.getMessage());
            req.getRequestDispatcher("/").forward(req, resp);
        }

    }
}