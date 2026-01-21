package es.daw.biblioteca.controllers.autores;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.model.Libro;
import es.daw.biblioteca.repository.AutorDAO;
import es.daw.biblioteca.repository.GenericDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@WebServlet("/autores/editar")
public class EditarAutorServlet extends HttpServlet {

    private GenericDAO<Autor, Integer> aDAO;

    @Override
    public void init() throws ServletException {
        super.init();

        try {
            aDAO = new AutorDAO();
        } catch (SQLException e) {
            throw new RuntimeException("ERROR al inicializar el DAO" + e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String codigo = req.getParameter("id");
        if (codigo == null || codigo.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "El codigo no puede estar vacio");
            return; // Evitamos que se ejecute mas codigo
        }

        try {
            Optional<Autor> autorOpt = aDAO.findById(Integer.parseInt(codigo));
            if (autorOpt.isEmpty()) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "El autor no existe");
            }

            Autor autor = autorOpt.get();
            req.setAttribute("autor", autor);

            getServletContext().getRequestDispatcher("/autores/formularioAutor.jsp").forward(req, resp);
        } catch (SQLException e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id")); // El ID para actualizar es necesario (aunque este AI)
            String nombre = req.getParameter("nombre_autor");

            aDAO.update(new Autor(id,nombre));
        } catch (SQLException e) {
            req.setAttribute("error", e.getMessage());
            getServletContext().getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
            return; // <<<---- Poner return en todos los catch y a tomar por culo
        }

        resp.sendRedirect(req.getContextPath() + "/autores/listar");
    }
}
