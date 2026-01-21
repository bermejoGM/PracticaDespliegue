package es.daw.biblioteca.repository;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.model.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibroDAO implements GenericDAO<Libro, Integer> {

    private Connection conn;

    public LibroDAO() throws SQLException {
        conn = DBConnection.getConnection();
    }

    @Override
    public void save(Libro entity) throws SQLException {
        String sql = "INSERT INTO Book (title, author_id, publication_date) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getTitle());
            ps.setInt(2, entity.getAuthor_id());
            ps.setString(3, entity.getPublication_date());

            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Libro> findById(Integer codigo) throws SQLException {
        String sql = "SELECT * FROM Book WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Libro libro = new Libro(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getInt("author_id"),
                        rs.getString("publication_date")
                );
                return Optional.of(libro);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Libro> findAll() throws SQLException {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM Book";

        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                libros.add(
                        new Libro(
                                rs.getInt("id"),
                                rs.getString("title"),
                                rs.getInt("author_id"),
                                rs.getString("publication_date")
                        )
                );
            }
        }

        return libros;
    }

    @Override
    public void update(Libro entity) throws SQLException {
        String sql = "UPDATE Book SET  title=?, author_id=?, publication_date=? WHERE id=?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, entity.getTitle());
            ps.setInt(2, entity.getAuthor_id());
            ps.setString(3, entity.getPublication_date());
            ps.setInt(4, entity.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Book WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
