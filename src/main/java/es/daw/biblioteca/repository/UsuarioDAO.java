package es.daw.biblioteca.repository;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.model.Usuario;

import javax.sql.DataSource;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDAO implements GenericDAO<Usuario, Integer> {

    // Consultas SQL preparadas
    private static final String INSERT_SQL = "INSERT INTO Users (email, password) VALUES (?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT id, email, password FROM Users WHERE id = ?";
    private static final String SELECT_ALL_SQL = "SELECT id, email, password FROM Users";
    private static final String UPDATE_SQL = "UPDATE Users SET email = ?, password = ? WHERE id = ?";
    private static final String DELETE_SQL = "DELETE FROM Users WHERE id = ?";
    private static final String SELECT_BY_EMAIL_SQL = "SELECT id, email, password FROM users WHERE email = ?";

    private Connection conn;

    public UsuarioDAO() throws SQLException {
        conn = DBConnection.getConnection();
    }

    // Hacer comprobaciones si existe ya el usuario antes de insertar
    @Override
    public void save(Usuario entity) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, entity.getEmail());
            ps.setString(2, entity.getPassword());

            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Usuario> findById(Integer id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getString("email"),
                        rs.getString("password")
                );
                return Optional.of(usuario);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Usuario> findAll() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                usuarios.add(
                        new Usuario(
                                rs.getInt("id"),
                                rs.getString("email"),
                                rs.getString("password")
                        )
                );
            }
        }

        return usuarios;
    }

    @Override
    public void update(Usuario entity) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, entity.getEmail());
            ps.setString(2, entity.getPassword());
            ps.setInt(3, entity.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Optional<Usuario> findByEmail(String email) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SELECT_BY_EMAIL_SQL)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setPassword(rs.getString("password"));
                    return Optional.of(usuario);
                }
            }
        }
        return Optional.empty();
    }

    public boolean emailExists(String email) throws SQLException {
        return findByEmail(email).isPresent();
    }
}